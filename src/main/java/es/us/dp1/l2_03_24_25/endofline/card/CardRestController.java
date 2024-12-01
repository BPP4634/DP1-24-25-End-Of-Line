package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/cards")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Cards")
public class CardRestController {

    @Autowired
    private CardService cardService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200?placed=true&orderBy=placedDate
    @GetMapping(value = "/matches/{matchId}")
    public ResponseEntity<List<CardResponseDTO>> findAllCardsInMatch(
            @PathVariable("matchId") Integer matchId,
            @RequestParam(name = "placed", required = true) Boolean placed,
            @RequestParam(name = "orderBy", required = false) String orderBy) {
        List<Card> cards = cardService.getAllCards(matchId, placed, orderBy);
        List<CardResponseDTO> cardResponseDTOs = cards.stream().map(c -> new CardResponseDTO(c)).toList();
        return new ResponseEntity<>(cardResponseDTOs, HttpStatus.OK);
    }

    // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12?placed=false&orderBy=placedDate
    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<CardResponseDTO>> findCardsOfPlayerInMatch(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId,
            @RequestParam(name = "placed", required = true) Boolean placed,
            @RequestParam(name = "orderBy", required = false) String orderBy) {
        List<Card> cards = cardService.getAllCardsOfPlayer(matchId, userId, placed, orderBy);
        List<CardResponseDTO> cardResponseDTOs = cards.stream().map(c -> new CardResponseDTO(c)).toList();
        return new ResponseEntity<>(cardResponseDTOs, HttpStatus.OK);
    }

    @PatchMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<List<CardResponseDTO>> changeTurn(
            @RequestBody @Valid List<CardRequestDTO> newcardRequestDTOs,
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        // Formato de ejemplo: localhost:8000/api/v1/cards/matches/200/users/12
        User currentUser = userService.findCurrentUser();
        Match matchOfPlayer = matchService.findCurrentMatchOfPlayer(userId);
        List<Card> newCards = newcardRequestDTOs.stream().map(c-> new Card(c, matchOfPlayer, currentUser)).toList();
        // TODO: Hacer esta comprobacion mas adelante Boolean playerInMatchIsOwnerOfNewCards = newCards.stream().allMatch(c-> c.getMatch().equals(matchOfPlayer) && c.getPlayer().equals(currentUser));
        if (userId.equals(currentUser.getId()) && matchOfPlayer != null && matchOfPlayer.getId() == matchId) {
            Match match = matchService.findMatchById(matchId);
            User player = userService.findUserById(userId);
            Integer turn = match.getTurn();
            List<User> remainingPlayers = match.getMatchOrder();
            if (remainingPlayers.get(turn).equals(player)) {
                cardService.validateTurn(newCards, match, player);
                matchService.checkGameOver(match);
                if (matchService.checkEndOfMatch(remainingPlayers)) {
                    matchService.finishMatch(match);
                } else {
                    matchService.updateNewTurn(match, player);
                }
            } else {
                throw new AccessDeniedException();
            }
        } else {
            throw new AccessDeniedException();
        }
        List<CardResponseDTO> cardResponseDTOs = newCards.stream().map(c -> new CardResponseDTO(c)).toList();
        return new ResponseEntity<>(cardResponseDTOs, HttpStatus.OK);
    }

}
