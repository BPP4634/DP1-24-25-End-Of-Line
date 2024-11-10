package es.us.dp1.l2_03_24_25.endofline.match;

import java.lang.StackWalker.Option;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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

    @GetMapping
    public ResponseEntity<List<MatchDTO>> findAll() {
        List<MatchDTO> matches = matchService.findAll().stream().map(MatchDTO::new).toList();
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }

    @GetMapping("/joinable")
    public ResponseEntity<List<MatchDTO>> findWaiting() {
        Set<MatchStatus> statuses = new HashSet<>();
        statuses.add(MatchStatus.ESPERANDO);
        return findAllOfStatuses(statuses);
    }

    @GetMapping("/watchable")
    public ResponseEntity<List<MatchDTO>> findStarted() {
        Set<MatchStatus> statuses = new HashSet<>();
        statuses.add(MatchStatus.COMPLETO);
        statuses.add(MatchStatus.EMPEZADO);
        return findAllOfStatuses(statuses);
    }

    private ResponseEntity<List<MatchDTO>> findAllOfStatuses(Set<MatchStatus> statuses) {
        List<MatchDTO> matches = matchService.findAll().stream().filter(m -> statuses.contains(m.getStatus()))
        .map(MatchDTO::new).toList();
        return new ResponseEntity<>(matches, HttpStatus.OK);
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

    @PutMapping(value = "/join/{matchId}")
    public ResponseEntity<Match> addNewPlayer(@PathVariable("matchId") Integer matchId) {
        Match matchToJoin = matchService.findMatchById(matchId);
        User playerToJoin = userService.findCurrentUser();
        Match matchUpdated = matchService.addNewPlayer(matchToJoin, playerToJoin);
        return new ResponseEntity<>(matchUpdated, HttpStatus.OK);
    }



    @GetMapping(value = "/actual")
    public ResponseEntity<Optional<Match>> findMatchPlaying() {
        User actualPlayer = userService.findCurrentUser();
        Optional<Match> match = matchService.findCurrentMatchOfPlayer(actualPlayer);
        return new ResponseEntity<>(match, HttpStatus.OK);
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
        if (!matchService.findCurrentMatchOfPlayer(creator).isEmpty()) {
            throw new MoreThanOneMatchException(creator.getUsername() + " is already in a Match");
        }
        Match m = new Match();
        m.setName(match.getName());
        m.setMode(match.getMode());
        m.setCreator(creator);
        m.setPlayers(List.of(creator));
        m.setMaxPlayers(match.getMaxPlayers());
        m = matchService.saveMatch(m);

        return new ResponseEntity<>(m, HttpStatus.CREATED);
    }

    @DeleteMapping(value = "{matchId}")
    public ResponseEntity<MessageResponse> delete(@PathVariable("matchId") Integer id) {
        RestPreconditions.checkNotNull(matchService.findMatchById(id), "Match", "ID", id);
        matchService.deleteMatch(id);
        return new ResponseEntity<>(new MessageResponse("Match deleted!"), HttpStatus.OK);
    }

    @DeleteMapping(value = "/{matchId}/player/{playerId}")
    public ResponseEntity<MessageResponse> deletePlayerFromMatch(@PathVariable("matchId") Integer matchId, @PathVariable("playerId") Integer playerId) {
        Optional<Match> match = Optional.of(matchService.findMatchById(matchId));
        User playerToExit = userService.findUserById(playerId);
        User actualPlayer = userService.findCurrentUser();
        matchService.removePlayerFromMatch(match, playerToExit, actualPlayer);
        return new ResponseEntity<>(new MessageResponse("Player deleted from match!"), HttpStatus.OK);
    }

    @DeleteMapping(value = "/exit")
    public ResponseEntity<MessageResponse> deletePlayerInMatch() {
        User playerToExit = userService.findCurrentUser();
        Optional<Match> match = matchService.findCurrentMatchOfPlayer(playerToExit);
        matchService.removePlayerFromMatch(match, playerToExit, playerToExit);
        return new ResponseEntity<>(new MessageResponse("Me gustan los melocotones con pelo (estoy cansado de escribir código)"), HttpStatus.OK);
    }
    

}
