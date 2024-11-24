package es.us.dp1.l2_03_24_25.endofline.match;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;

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
import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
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

    @Autowired
    private CardService cardService;

    // TODO: ver si se podría poner el objeto User, de user actual, como un atributo
    // global de esta clase
    // ya que en casi todos lo métodos se utiliza, para no repetir tanto código

    // TODO: además de poner los nombres de las rutas en condiciones (siempre rutas
    // con los elementos de tablas),
    // corregir verbos http si hiciera falta y
    // hacer que todos los métodos devuelvan el elemento modificado (a no ser que se
    // elimine por completo)
    // más que nada por convenio y según lo aprendido en el año pasado. Seguramente
    // haya que modificar código, no solo rutas,
    // ya que se podrán unir varias

    @GetMapping
    public ResponseEntity<List<MatchDTO>> findAll() {
        List<MatchDTO> matches = matchService.findAll().stream().map(MatchDTO::new).toList();
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }

    @GetMapping("/joinable")
    public ResponseEntity<List<MatchDTO>> findWaiting() {
        List<MatchDTO> matches = matchService.findByStatusEsperando().stream().map(MatchDTO::new).toList();
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }

    @GetMapping("/watchable")
    public ResponseEntity<List<MatchDTO>> findWatchable() {
        List<MatchDTO> matches = matchService.findWatchable().stream().map(MatchDTO::new).toList();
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

    @GetMapping(value = "/created/{userId}")
    public ResponseEntity<List<MatchDTO>> findMatchesCreatedByUser(@PathVariable("userId") Integer userId) {
        List<MatchDTO> matches = matchService.findMatchesCreatedByUser(userId).stream().map(MatchDTO::new).toList();
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }

    @GetMapping(value = "/played/{userId}")
    public ResponseEntity<List<MatchDTO>> findMatchesPlayedByUser(@PathVariable("userId") Integer userId) {
        List<MatchDTO> matches = matchService.findMatchesPlayedByUser(userId).stream().map(MatchDTO::new).toList();
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }

    @PutMapping(value = "/join/{matchId}")
    public ResponseEntity<Match> addNewPlayer(@PathVariable("matchId") Integer matchId) {
        Match matchToJoin = matchService.findMatchById(matchId);
        User playerToJoin = userService.findCurrentUser();
        Match matchUpdated = matchService.addNewPlayer(matchToJoin, playerToJoin);
        return new ResponseEntity<>(matchUpdated, HttpStatus.OK);
    }

    @PutMapping(value = "/start/{matchId}")
    public ResponseEntity<Match> startMatch(@PathVariable("matchId") Integer matchId) {
        Match matchToStart = matchService.findMatchById(matchId);
        Date actualDate = Date.from(Instant.now());
        User actualPlayer = userService.findCurrentUser();
        Match matchStarted = matchService.startMatch(matchToStart, actualDate, actualPlayer);
        return new ResponseEntity<>(matchStarted, HttpStatus.OK);
    }

    // Aquí sí he dejado el optional para que en caso de que el jugador no esté
    // jugando, no devuelva código de error
    @GetMapping(value = "/actual")
    public ResponseEntity<Optional<Match>> findMatchPlaying() {
        User actualPlayer = userService.findCurrentUser();
        Match match = matchService.findCurrentMatchOfPlayer(actualPlayer);
        Optional<Match> matchToSend = match == null ? Optional.empty() : Optional.of(match);
        return new ResponseEntity<>(matchToSend, HttpStatus.OK);
    }

    @PutMapping("/{matchId}/changeTurn/{playerId}")
    public ResponseEntity<Match> changeTurn(@RequestBody @Valid List<Card> cartasColocadas,
            @PathVariable("matchId") Integer matchId,
            @PathVariable("playerId") Integer playerId) {
        Match match = matchService.findMatchById(matchId);
        User player = userService.findUserById(playerId);
        Card lastCardPlaced = cardService.getLastCardPlaced(matchId, playerId);
        List<Card> allCardsPlaced = cardService.getAllCardsPlaced(matchId);
        Integer maxNumberOfCardsToPlace = match.getMaxNumberOfCardsToPlaceByRound();
        Integer boardSize = match.getBoardSize();
        cardService.validateTurn(cartasColocadas, lastCardPlaced, allCardsPlaced, maxNumberOfCardsToPlace, boardSize);
        // TODO: (buscar metodo en matchService para mas info)
        // matchService.checkGameOver();
        List<User> remainingPlayers = match.getMatchOrder();
        if (matchService.checkEndOfMatch(remainingPlayers)) {
            matchService.finishMatch(match);
        } else {
            matchService.updateNewTurn(match, player);
        }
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
        if (matchService.findCurrentMatchOfPlayer(creator) != null) {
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
        return new ResponseEntity<>(new MessageResponse("Match deleted!"), HttpStatus.NO_CONTENT);
    }

    @DeleteMapping(value = "/{matchId}/player/{playerId}")
    public ResponseEntity<MessageResponse> deletePlayerFromMatch(@PathVariable("matchId") Integer matchId,
            @PathVariable("playerId") Integer playerId) {
        Match match = matchService.findMatchById(matchId);
        User playerToExit = userService.findUserById(playerId);
        User actualPlayer = userService.findCurrentUser();
        matchService.removePlayerFromMatch(match, playerToExit, actualPlayer);
        return new ResponseEntity<>(new MessageResponse("Player deleted from match!"), HttpStatus.OK);
    }

    @DeleteMapping(value = "/exit")
    public ResponseEntity<MessageResponse> deleteOwnPlayerFromMatch() {
        User playerToExit = userService.findCurrentUser();
        Match match = matchService.findCurrentMatchOfPlayer(playerToExit);
        matchService.removePlayerFromMatch(match, playerToExit, playerToExit);
        return new ResponseEntity<>(new MessageResponse("You have exited the match"), HttpStatus.OK);
    }

}
