package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/cards")
public class CardRestController {
    
    @GetMapping(value = "/matches/{matchId}")
    public ResponseEntity<List<Card>> findAllCardsInMatch(
        @PathVariable("matchId") Integer matchId,
        @RequestParam(name = "placed", required = true) Boolean placed, 
        @RequestParam(name = "orderBy", required = true) String orderBy){
        //TODO: hacer que devuelva todas las cartas de una partida, ordenadas por el atributo orderBy de la petición y según si están colocadas o no por el atributo placed
        //Formato de ejemplo: localhost:8000/api/v1/cards/matches/200?placed=true&orderBy=placedDate
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<Card>> findCardsOfPlayerInMatch(
        @PathVariable("matchId") Integer matchId,
        @PathVariable("userId") Integer userId,
        @RequestParam(name = "placed", required = true) Boolean placed, 
        @RequestParam(name = "orderBy", required = true) String orderBy){
        //TODO: hacer que devuelva todas las cartas de un jugador en una partida, ordenadas por el atributo orderBy de la petición y según si están colocadas o no por el atributo placed
        //Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12?placed=false&orderBy=placedDate
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

    @PutMapping("/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<Card>> changeTurn(
            @RequestBody @Valid List<Card> newCards,
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId
            ){
        //TODO: hacer que coloque las cartas de un jugador en la partida
        //Debe comprobar además de que el usuario que se le pasa es el actual y que la partida la está jugando el jugador:
        //1. Las cartas colocadas estaban en la mano del jugador
        //2. No se sobrepasa el límite de cartas colocadas por ronda
        //3. El jugador que hace la petición es el al que le toca ahora en la partida
        //4. Detectar anomalía para disminuir el valor de energía del jugador si la energía es > 0
        //Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12
        //Body: [Card(bla, bla, bla), Card(bla, bla, bla)]

        //He comentado el código por:
        //1. Debe devolver una lista de las cartas colocadas, ya que lo que tu envías son cartas, no el match
        //2. He cambiado de nombre una variable que estaba en español
        //3. Los servicios no están importados en este controller

        /* 
        Match match = matchService.findMatchById(matchId);
        User player = userService.findUserById(playerId);
        Card lastCardPlaced = cardService.getLastCardPlaced(matchId, playerId);
        List<Card> allCardsPlaced = cardService.getAllCardsPlaced(matchId);
        Integer maxNumberOfCardsToPlace = match.getMaxNumberOfCardsToPlaceByRound();
        Integer boardSize = match.getBoardSize();
        cardService.validateTurn(cartasColocadas, lastCardPlaced, allCardsPlaced, maxNumberOfCardsToPlace, boardSize);
        matchService.checkGameOver(match);
        List<User> remainingPlayers = match.getMatchOrder();
        if (matchService.checkEndOfMatch(remainingPlayers)) {
            matchService.finishMatch(match);
        } else {
            matchService.updateNewTurn(match, player);
        }
        return new ResponseEntity<>(match, HttpStatus.OK);
        */
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

}
