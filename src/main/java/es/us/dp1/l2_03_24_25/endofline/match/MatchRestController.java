package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidMatchStartException;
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
import es.us.dp1.l2_03_24_25.endofline.util.RestPreconditions;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/matches")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Matches")
class MatchRestController {

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<LimitedMatchDTO>> findAll(
            @RequestParam(name = "filter", required = false) String filter,
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "size", required = false) Integer size) {
        Sort sortForMatches = Sort.by(
                Order.asc("endDate"),
                Order.asc("startDate"),
                Order.asc("joinable"),
                Order.asc("joinability"));
        Pageable pageable = AuxForPageable.obtainPage(page, size, sortForMatches);
        List<Match> matches = matchService.findAllByFilter(filter, pageable);
        List<LimitedMatchDTO> matchesDTO = matches.stream().map(LimitedMatchDTO::new).toList();
        return new ResponseEntity<>(matchesDTO, HttpStatus.OK);
    }

    @GetMapping(value = "/{matchId}")
    public ResponseEntity<MatchDTO> findMatchById(@PathVariable("matchId") Integer matchId) {
        Match match = matchService.findMatchById(matchId);
        if (match == null) {
            throw new ResourceNotFoundException("Match " + matchId + " not found");
        }
        MatchDTO m = new MatchDTO(match);
        return new ResponseEntity<>(m, HttpStatus.OK);
    }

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

    @GetMapping(value = "/{matchId}/users/{userId}")
    public ResponseEntity<LimitedMatchDTO> addNewSpectator(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match matchToWatch = matchService.findMatchById(matchId);
        User playerToWatch = userService.findUserById(userId);
        User actualPlayer = userService.findCurrentUser();
        if (!playerToWatch.equals(actualPlayer)) {
            throw new NotTheUserException(matchToWatch.getName(), playerToWatch.getUsername(),
                    actualPlayer.getUsername());
        }
        Match matchUpdated = matchService.addNewSpectator(matchToWatch, playerToWatch);
        LimitedMatchDTO matchDTO = new LimitedMatchDTO(matchUpdated);
        return new ResponseEntity<>(matchDTO, HttpStatus.OK);
    }

    @PostMapping(value = "/{matchId}/users/{userId}")
    public ResponseEntity<LimitedMatchDTO> addNewPlayer(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match matchToJoin = matchService.findMatchById(matchId);
        User playerToJoin = userService.findUserById(userId);
        User actualPlayer = userService.findCurrentUser();
        if (!playerToJoin.equals(actualPlayer)) {
            throw new NotTheUserException(matchToJoin.getName(), playerToJoin.getUsername(),
                    actualPlayer.getUsername());
        }
        Match matchUpdated = matchService.addNewPlayer(matchToJoin, playerToJoin);
        LimitedMatchDTO matchDTO = new LimitedMatchDTO(matchUpdated);
        return new ResponseEntity<>(matchDTO, HttpStatus.OK);
    }

    @PatchMapping(value = "/{matchId}/start")
    public ResponseEntity<LimitedMatchDTO> startMatch(@PathVariable("matchId") Integer matchId) {
        Match matchToStart = matchService.findMatchById(matchId);
        User actualPlayer = userService.findCurrentUser();
        if (matchToStart == null) {
            throw new LessThanZeroMatch("No puedes empezar una partida si no estás en ninguna partida");
        } else if (!matchToStart.getCreator().equals(actualPlayer)) {
            throw new NotTheCreatorException(matchToStart.getName(), actualPlayer.getUsername());
        } else if (matchToStart.players.size() <= 1) {
            throw new InvalidMatchStartException();
        }
        Match matchStarted = matchService.startMatch(matchToStart);
        LimitedMatchDTO matchDTO = new LimitedMatchDTO(matchStarted);
        return new ResponseEntity<>(matchDTO, HttpStatus.OK);
    }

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
        return new ResponseEntity<>(mDTO, HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/{matchId}")
    public ResponseEntity<MessageResponse> delete(@PathVariable("matchId") Integer id) {
        Match match = matchService.findMatchById(id);
        RestPreconditions.checkNotNull(match, "Match", "ID", id);
        matchService.deleteMatch(match);
        return new ResponseEntity<>(new MessageResponse("Match deleted!"), HttpStatus.NO_CONTENT);
    }

    @DeleteMapping(value = "/{matchId}/users/{userId}")
    public ResponseEntity<MessageResponse> deletePlayerFromMatch(@PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match match = matchService.findMatchById(matchId);
        User playerToRemove = userService.findUserById(userId);
        User actualPlayer = userService.findCurrentUser();
        if (match == null) {
            throw new LessThanZeroMatch("The match does not exists");
        } else if (!match.getPlayers().contains(playerToRemove)) {
            throw new LessThanZeroMatch("The players is not in the match");
        }
        matchService.removePlayerFromMatch(match, playerToRemove, actualPlayer);
        return new ResponseEntity<>(new MessageResponse("Player deleted from match!"), HttpStatus.OK);
    }

}
