package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.auth.payload.response.MessageResponse;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.CannotAddToMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.LessThanZeroMatch;
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotLoggedInException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheCreatorException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheUserException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import es.us.dp1.l2_03_24_25.endofline.util.AuxForPageable;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/matches")
@SecurityRequirement(name = "bearerAuth")
@Slf4j
@Tag(name = "Matches", description = "Match management API")
class MatchRestController {

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @Operation(
		summary = "Retrieve a page of matches",
		description = "Get a page of marches with an optional filter by type.")
    @GetMapping
    public ResponseEntity<Page<LimitedMatchDTO>> findAll(
            @RequestParam(name = "filter", required = false) String filter,
            Pageable pageable) {
        Sort sortForMatches = Sort.by(
                Order.asc("endDate"),
                Order.asc("joinable"),
                Order.desc("startDate"),
                Order.asc("joinability"),
                Order.asc("id"));
        pageable = AuxForPageable.obtainPage(pageable.getPageNumber(), pageable.getPageSize(), sortForMatches);
        Page<Match> matches = matchService.findAllByFilter(filter, pageable);
        List<LimitedMatchDTO> matchesDTO = matches.stream().map(LimitedMatchDTO::new).toList();
        Page<LimitedMatchDTO> res = new PageImpl<>(matchesDTO, pageable, matches.getTotalElements());
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    @Operation(
		summary = "Retrieve a match by id",
		description = "Get a match by specifying its id.")
    @GetMapping(value = "/{matchId}")
    public ResponseEntity<MatchDTO> findMatchById(@PathVariable("matchId") Integer matchId) {
        User currentUser = userService.findCurrentUser();
        Match match = matchService.findMatchById(matchId);
        matchService.checkUserCanBeInMatch(match, currentUser);
        if (match.getStartDate() != null && match.getEndDate() == null) {
            matchService.checkTimeHasPassed(match);
        }
        MatchDTO m = new MatchDTO(match);
        return new ResponseEntity<>(m, HttpStatus.OK);
    }

    @Operation(
		summary = "Retrieve matches of an user",
		description = "Get matches in which an user has played by specifying their id.")
    @GetMapping(value = "/users/{userId}")
    public ResponseEntity<List<MatchDTO>> findMatchesOfUser(
            @PathVariable("userId") Integer userId,
            @RequestParam(name = "filter", required = true) String filter,
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "size", required = false) Integer size) {
        Sort sortForMatches = Sort.by(
                Order.desc("startDate"));
        Pageable pageable = AuxForPageable.obtainPage(page, size, sortForMatches);
        User player = userService.findUserById(userId);
        List<Match> matches = matchService.findMatchesOfUser(player, filter, pageable);
        List<MatchDTO> matchesDTO = matches.stream().map(MatchDTO::new).toList();
        return new ResponseEntity<>(matchesDTO, HttpStatus.OK);
    }

    @Operation(
		summary = "Add a player to a match",
		description = "Add an user to a match by specifying their ids. They will not be added if "+
        "the user logged in is not the same that is being added to the match, "+
        "the match has reached the maximum of players or has already started.")
    @PostMapping(value = "/{matchId}/users/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<LimitedMatchDTO> addNewPlayer(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId){
        Match match = matchService.findMatchById(matchId);
        User user = userService.findUserById(userId);
        User actualPlayer = userService.findCurrentUser();
        if (!user.equals(actualPlayer)) {
            throw new NotTheUserException(match.getName(), user.getUsername(), actualPlayer.getUsername());
        }
        if (!match.getStatus().equals(MatchStatus.ESPERANDO)) {
            throw new CannotAddToMatchException(match.getName(), actualPlayer.getUsername(), match.getStatus());
        }
        Match matchUpdated = matchService.addNewPlayer(match, user);
        LimitedMatchDTO matchDTO = new LimitedMatchDTO(matchUpdated);
        log.info(user.getUsername() + " was added to the match " + match.getName());
        return new ResponseEntity<>(matchDTO, HttpStatus.CREATED);
    }

    @Operation(
		summary = "Starts a match",
		description = "Starts a match by specifying its id. It can only be started by the creator, and only if "+
        "it's satisfied the minimum of players and the match hasn't already started.")
    @PatchMapping(value = "/{matchId}/start")
    public ResponseEntity<LimitedMatchDTO> startMatch(@PathVariable("matchId") Integer matchId) {
        Match matchToStart = matchService.findMatchById(matchId);
        User actualPlayer = userService.findCurrentUser();
        if (!matchToStart.getCreator().equals(actualPlayer)) {
            throw new NotTheCreatorException(matchToStart.getName(), actualPlayer.getUsername());
        } else if (matchToStart.players.size() <= 1) {
            throw new InvalidMatchException("2 players are required to start match");
        } else if (matchToStart.getMode().equals(MatchMode.COOPERATIVE) && matchToStart.getPlayers().size() <= 2) {
            throw new InvalidMatchException("Cooperative match requires more than 2 players to start");
        } else if (matchToStart.getStartDate()!=null) {
            throw new InvalidMatchException("The match has already started");
        }
        Match matchStarted = matchService.startMatch(matchToStart);
        LimitedMatchDTO matchDTO = new LimitedMatchDTO(matchStarted);
        log.info(actualPlayer.getUsername() + " started the match " + matchToStart.getName());
        return new ResponseEntity<>(matchDTO, HttpStatus.OK);
    }

    @Operation(
		summary = "Creates a match",
		description = "An user creates a match if they aren't already in a match.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<LimitedMatchDTO> create(@RequestBody @Valid CreateMatch match) {
        User creator;
        try {
            creator = userService.findCurrentUser();
        } catch (ResourceNotFoundException err) {
            throw new NotLoggedInException();
        }
        if (matchService.findCurrentMatchOfPlayer(creator) != null) {
            throw new MoreThanOneMatchException(creator.getUsername() + " is already in a Match");
        }

        Match m = matchService.initializeMatch(match, creator);
        LimitedMatchDTO mDTO = new LimitedMatchDTO(m);
        log.info(creator.getUsername() + " started the match " + m.getName());
        return new ResponseEntity<>(mDTO, HttpStatus.CREATED);
    }

    @Operation(
		summary = "Deletes a match",
		description = "An user deletes a match by specifying its id. "+
        "This operation must be performed by a user authenticated as a Admin.")
    @DeleteMapping(value = "/{matchId}")
    public ResponseEntity<MessageResponse> delete(@PathVariable("matchId") Integer id) {
        Match match = matchService.findMatchById(id);
        User actualPlayer = userService.findCurrentUser();
        if (!actualPlayer.hasAuthority("ADMIN")) {
            throw new AccessDeniedException("Only the admin can delete a match!");
        }
        matchService.deleteMatch(match);
        log.info(actualPlayer.getUsername() + " deleted the match " + match.getName());
        return new ResponseEntity<>(new MessageResponse("Match deleted!"), HttpStatus.NO_CONTENT);
    }

    @Operation(
		summary = "Deletes a player from a match",
		description = "Deletes a player from a match by specifying their ids. "+
        "If it's performed before the match has started, "+
        "it can only be done by the creator of the match or the user themselves. "+
        "Once the match has started, it can only be done by the user themselves")
    @DeleteMapping(value = "/{matchId}/users/{userId}")
    public ResponseEntity<MessageResponse> deletePlayerFromMatch(@PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match match = matchService.findMatchById(matchId);
        User playerToRemove = userService.findUserById(userId);
        User actualPlayer = userService.findCurrentUser();
        if (!match.getPlayers().contains(playerToRemove)) {
            throw new LessThanZeroMatch("The players is not in the match");
        }
        matchService.removePlayerFromMatch(match, playerToRemove, actualPlayer);
        if (actualPlayer.equals(playerToRemove)) {
            log.info(actualPlayer.getUsername() + " left the match " +match.getName());
        } else {
            log.info(actualPlayer.getUsername() + " deleted the player "+playerToRemove.getUsername()+
                "from the match " + match.getName());
        }
        return new ResponseEntity<>(new MessageResponse("Player deleted from match!"), HttpStatus.OK);
    }

    @Operation(
		summary = "Set an user as a spectator of a match",
		description = "Set an user as a spectator of a match by specifying their ids. "+
        "The spectator must be an admin, a player of the match, friends with every player of the match "+
        "(if it's public) or invited to the match (if it's private).")
    @PatchMapping(value = "/{matchId}/spectate/{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<MatchDTO> spectateMatch(
			@PathVariable("matchId") Integer matchId,
			@PathVariable("userId") Integer userId) {
        Match match = matchService.findMatchById(matchId);
        User currentUser = userService.findCurrentUser();
        if (currentUser.getId().equals(userId) && (match.getPlayers().contains(currentUser) ||
        match.getPlayers().stream().allMatch(p -> p.getFriends().contains(currentUser)) ||
        !match.getMatchGuests().isEmpty() && match.getMatchGuests().contains(currentUser) ||
        currentUser.getAuthority().getAuthority().equals("ADMIN"))) {
			userService.userSpectateMatch(currentUser, matchId);
		} else {
			throw new AccessDeniedException(currentUser.getUsername()+" cannot spectate the match " + match.getName());
		}
		MatchDTO matchUpdated = new MatchDTO(match);
        log.info(currentUser.getUsername() + " spectated the match " + match.getName());
		return new ResponseEntity<>(matchUpdated, HttpStatus.OK);
	}

}
