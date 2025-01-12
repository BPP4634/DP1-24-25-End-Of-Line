package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/cards")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Cards", description = "Card management API")
public class CardRestController {

    @Autowired
    private CardService cardService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200?placed=true&orderBy=placedDate
    @Operation(summary = "Retrieve a list of cards by matchId",
    description = "Get all cards in match with the option to order by "+
            " a parameter and filter by those which are placed." +
            "This operation must be performed by a match player, an admin user, " +
            "spectators (if the match is public) or guests (if the match is private).")
    @GetMapping(value = "/matches/{matchId}")
    public ResponseEntity<List<CardResponseDTO>> findAllCardsInMatch(
            @PathVariable("matchId") Integer matchId,
            @RequestParam(name = "placed", required = true) Boolean placed,
            @RequestParam(name = "orderBy", required = false) String orderBy) {
        Match match = matchService.findMatchById(matchId);
        List<Card> cards = cardService.getAllCards(match, placed);
        User currentUser = userService.findCurrentUser();
        matchService.checkUserCanBeInMatch(match, currentUser);
        List<CardResponseDTO> cardResponseDTOs = cards.stream().map(c -> new CardResponseDTO(c)).toList();
        return new ResponseEntity<>(cardResponseDTOs, HttpStatus.OK);
    }

    // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12?placed=false&orderBy=placedDate
    @Operation(summary = "Retrieve a list of cards by matchId and userId",
    description = "Get all cards of a player in match with the option to order by "+
            " a parameter and filter by those which are placed." +
            "This operation must be performed by a match player, an admin user, " +
            "spectators (if the match is public) or guests (if the match is private).")
    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<CardResponseDTO>> findCardsOfPlayerInMatch(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId,
            @RequestParam(name = "placed", required = true) Boolean placed,
            @RequestParam(name = "orderBy", required = false) String orderBy) {
        Match match = matchService.findMatchById(matchId);
        User user = userService.findUserById(userId);
        User currentUser = userService.findCurrentUser();
        matchService.checkUserCanBeInMatch(match, currentUser);
        List<Card> cards = cardService.getAllCardsOfPlayer(match, user, placed);
        List<CardResponseDTO> cardResponseDTOs = cards.stream().map(c -> new CardResponseDTO(c)).toList();
        return new ResponseEntity<>(cardResponseDTOs, HttpStatus.OK);
    }

    @Operation(summary = "Update first hand of player' cards",
    description = "Change first hand of cards by specifying their matchId and userId. "+
            "This operation must be performed by the player who owns cards")
    @PutMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<CardResponseDTO>> changeFirstCards(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match match = matchService.findMatchById(matchId);
        User user = userService.findUserById(userId);
        User currentUser = userService.findCurrentUser();
        if (userId.equals(currentUser.getId())) {
            cardService.changeFirstCards(match, user);
        } else {
            throw new AccessDeniedException(currentUser.getUsername() + 
            " cannot change first cards of " + user.getUsername() + ", in "+ match.getName() + " match");
        }
        List<Card> newCards = cardService.getAllCardsOfPlayer(match, user, false);
        List<CardResponseDTO> cardResponseDTOs = newCards.stream().map(c -> new CardResponseDTO(c)).toList();
        return new ResponseEntity<>(cardResponseDTOs, HttpStatus.OK);
    }
    
    // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12
    @Operation(
        summary = "Change turn",
        description = "Send the cards placed during a turn by a player and update all match information. "+
        "This operation must be performed by the player who owns cards"
    )
    @PatchMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<CardResponseDTO>> changeTurn(
            @RequestBody(required = false) @Valid List<CardRequestDTO> newcardRequestDTOs,
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        if (newcardRequestDTOs == null) {
            newcardRequestDTOs = new ArrayList<>();
        }
        User currentUser = userService.findCurrentUser();
        User player = userService.findUserById(userId);
        Match matchOfPlayer = matchService.findCurrentMatchOfPlayer(player);
        List<Card> newCards = newcardRequestDTOs.stream().map(c -> new Card(c, matchOfPlayer, currentUser)).toList();
        if (userId.equals(currentUser.getId()) && matchOfPlayer != null && matchOfPlayer.getId().equals(matchId)) {
            Match match = matchService.findMatchById(matchId);
            Integer turn = match.getTurn();
            List<User> remainingPlayers = match.getMatchOrder();
            if (remainingPlayers.get(turn).equals(player)) {
                cardService.validateTurn(newCards, match, player);
                matchService.checkGameOver(match, newCards);
                if (match.getEndDate() == null) {
                    matchService.updateNewTurn(match);
                }
            } else {
                throw new AccessDeniedException("It's not the turn of "+ player.getUsername() + " in "+ match.getName() + " match");
            }
        } else {
            throw new AccessDeniedException();
        }
        List<CardResponseDTO> cardResponseDTOs = newCards.stream().map(c -> new CardResponseDTO(c)).toList();
        return new ResponseEntity<>(cardResponseDTOs, HttpStatus.OK);
    }

}
