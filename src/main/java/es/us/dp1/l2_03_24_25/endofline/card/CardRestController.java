package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.state.State;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/cards")
public class CardRestController {

    @Autowired
    private CardService cardService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @Autowired
    private StateService stateService;


    //TODO: he cambiado que el orderBy sea opcional, hay que implementarlo
    // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200?placed=true&orderBy=placedDate
    @GetMapping(value = "/matches/{matchId}")
    public ResponseEntity<List<Card>> findAllCardsInMatch(
            @PathVariable("matchId") Integer matchId,
            @RequestParam(name = "placed", required = true) Boolean placed,
            @RequestParam(name = "orderBy", required = false) String orderBy) {
        List<Card> cards = cardService.getAllCards(matchId, placed, orderBy);
        return new ResponseEntity<>(cards, HttpStatus.OK);
    }

    //TODO: he cambiado que el orderBy sea opcional, hay que implementarlo
    // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12?placed=false&orderBy=placedDate
    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<Card>> findCardsOfPlayerInMatch(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId,
            @RequestParam(name = "placed", required = true) Boolean placed,
            @RequestParam(name = "orderBy", required = false) String orderBy) {
        List<Card> cards = cardService.getAllCardsOfPlayer(matchId, userId, placed, orderBy);
        return new ResponseEntity<>(cards, HttpStatus.OK);
    }

    @PutMapping("/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<Card>> changeTurn(
            @RequestBody @Valid List<Card> newCards,
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        // TODO: hacer que coloque las cartas de un jugador en la partida
        // Debe comprobar además de que el usuario que se le pasa es el actual y que la partida la está jugando el jugador:
        // 1. Las cartas colocadas estaban en la mano del jugador
        // 2. No se sobrepasa el límite de cartas colocadas por ronda
        // 3. El jugador que hace la petición es el al que le toca ahora en la partida
        // 4. Detectar anomalía para disminuir el valor de energía del jugador si la energía es > 0
        // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12
        // Body: [Card(bla, bla, bla), Card(bla, bla, bla)]

        User currentUser = userService.findCurrentUser();
        Match matchOfPlayer = matchService.findCurrentMatchOfPlayer(userId);
        if (currentUser.getId() == userId && matchOfPlayer.getId() == matchId) {
            Match match = matchService.findMatchById(matchId);
            User player = userService.findUserById(userId);
            State state = stateService.getTurnOfPlayer(match, player);
            List<Card> allCardsPlaced = cardService.getAllCardsPlaced(matchId);
            Integer maxNumberOfCardsToPlace = match.getMaxNumberOfCardsToPlaceByRound();
            maxNumberOfCardsToPlace=stateService.validateSelectedEnergy(state, maxNumberOfCardsToPlace, match, player);
            Card lastCardPlaced = cardService.getLastCardPlaced(matchId, userId);
            Integer boardSize = match.getBoardSize();
            cardService.validateTurn(newCards, lastCardPlaced, allCardsPlaced, maxNumberOfCardsToPlace, boardSize);
            matchService.checkGameOver(match);
            List<User> remainingPlayers = match.getMatchOrder();
            if (matchService.checkEndOfMatch(remainingPlayers)) {
                matchService.finishMatch(match);
            } else {
                matchService.updateNewTurn(match, player);
            }
        } else {
            throw new AccessDeniedException();
        }
        return new ResponseEntity<>(newCards, HttpStatus.OK);
    }

}
