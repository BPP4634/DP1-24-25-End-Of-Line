package es.us.dp1.l2_03_24_25.endofline.match;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotLoggedInException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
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

    // TODO: ver si se podría poner el objeto User, de user actual, como un atributo
    // global de esta clase
    // ya que en casi todos lo métodos se utiliza, para no repetir tanto código

    // TODO: ver si todos los métodos de los servicios tienen que obtener el id del
    // objeto o el objeto en sí, ya que ahora mismo hay una mezcla,
    // hay métodos que obtienen un objeto y otros que obtienen solo el id

    @GetMapping
    public ResponseEntity<List<MatchDTO>> findAll(
            @RequestParam(name = "filter", required = false) String filter) {
        List<Match> matches = new ArrayList<>();
        if (filter == null) {
            matches = matchService.findAll();
        } else if (filter.equals("active")) {
            matches = matchService.findActive();
        } else if (filter.equals("joinable")) {
            matches = matchService.findJoinable();
        } else if (filter.equals("watchable")) {
            matches = matchService.findWatchable();
        } else if (filter.equals("finished")) {
            matches = matchService.findFinished();
        }
        List<MatchDTO> matchesDTO = matches.stream().map(MatchDTO::new).toList();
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
            @RequestParam(name = "filter", required = true) String filter) {
        List<Match> matches = new ArrayList<>();
        if (filter.equals("created")) {
            matches = matchService.findMatchesCreatedByUser(userId);
        } else if (filter.equals("played")) {
            matches = matchService.findMatchesPlayedByUser(userId);
        } else if (filter.equals("started")) {
            Match possibleMatch = matchService.findCurrentMatchOfPlayer(userId);
            if (possibleMatch != null) {
                matches.add(possibleMatch);
            }
        } else {
            // TODO: Excepción personalizada
            throw new RuntimeException("No filter provided");
        }
        List<MatchDTO> matchesDTO = matches.stream().map(MatchDTO::new).toList();
        return new ResponseEntity<>(matchesDTO, HttpStatus.OK);
    }

    @PostMapping(value = "/{matchId}/users/{userId}")
    public ResponseEntity<MatchDTO> addNewPlayer(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match matchToJoin = matchService.findMatchById(matchId);
        User playerToJoin = userService.findUserById(userId);
        User actualPlayer = userService.findCurrentUser();
        if (!playerToJoin.equals(actualPlayer)) {
            // TODO: Excepción personalizada
            throw new RuntimeException("You cannot join external players");
        }
        Match matchUpdated = matchService.addNewPlayer(matchToJoin, playerToJoin);
        MatchDTO matchDTO = new MatchDTO(matchUpdated);
        return new ResponseEntity<>(matchDTO, HttpStatus.OK);
    }

    @PatchMapping(value = "/{matchId}/start")
    public ResponseEntity<MatchDTO> startMatch(@PathVariable("matchId") Integer matchId) {
        Match matchToStart = matchService.findMatchById(matchId);
        Date actualDate = Date.from(Instant.now());
        User actualPlayer = userService.findCurrentUser();
        Match matchStarted = matchService.startMatch(matchToStart, actualDate, actualPlayer);
        MatchDTO matchDTO = new MatchDTO(matchStarted);
        return new ResponseEntity<>(matchDTO, HttpStatus.OK);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Match> create(@RequestBody @Valid CreateMatch match) {
        User creator;
        try {
            creator = userService.findCurrentUser();
        } catch (ResourceNotFoundException err) {
            throw new NotLoggedInException();
        }
        if (matchService.findCurrentMatchOfPlayer(creator.getId()) != null) {
            throw new MoreThanOneMatchException(creator.getUsername() + " is already in a Match");
        }

        Match m = matchService.initializeMatch(match, creator);
        return new ResponseEntity<>(m, HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/{matchId}")
    public ResponseEntity<MessageResponse> delete(@PathVariable("matchId") Integer id) {
        RestPreconditions.checkNotNull(matchService.findMatchById(id), "Match", "ID", id);
        matchService.deleteMatch(id);
        return new ResponseEntity<>(new MessageResponse("Match deleted!"), HttpStatus.NO_CONTENT);
    }

    @DeleteMapping(value = "/{matchId}/users/{userId}")
    public ResponseEntity<MessageResponse> deletePlayerFromMatch(@PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match match = matchService.findMatchById(matchId);
        User playerToExit = userService.findUserById(userId);
        User actualPlayer = userService.findCurrentUser();
        matchService.removePlayerFromMatch(match, playerToExit, actualPlayer);
        return new ResponseEntity<>(new MessageResponse("Player deleted from match!"), HttpStatus.OK);
    }

}
