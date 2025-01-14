package es.us.dp1.l2_03_24_25.endofline.state;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotEnoughEnergy;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheUserException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.UnableToUseEnergyHere;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/states")
@SecurityRequirement(name = "bearerAuth")
@Slf4j
@Tag(name = "States", description = "State management API")
public class StateRestController {

    @Autowired
    private StateService stateService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @Autowired
    private CardService cardService;

    @Operation(
        summary = "Retrieves a state",
        description = "Retrieve the state of an user in a match by specifying their ids.")
    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<StateDTO> findStateOfPlayerInMatch(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match match = matchService.findMatchById(matchId);
        User user = userService.findUserById(userId);
        User currentUser = userService.findCurrentUser();
        matchService.checkUserCanBeInMatch(match, currentUser);
        State state = stateService.getTurnOfPlayer(match, user);
        StateDTO stateDTO = new StateDTO(state);
        return new ResponseEntity<>(stateDTO, HttpStatus.OK);
    }

    @Operation(
        summary = "A player uses energy",
        description = "A player uses a certain type of energy in a match. It can only be used by the player themselves "+
        " after the round 2 if they have at least 1 point of energy left and it's their turn.")
    @PatchMapping(value = "/matches/{matchId}/users/{userId}/energy/{energyType}")
    public ResponseEntity<StateDTO> useEnergy(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId,
            @PathVariable("energyType") String energyType) {
        User currentUser = userService.findCurrentUser();
        if (!userId.equals(currentUser.getId())) {
            throw new NotTheUserException(currentUser.getUsername() + " (nor anybody) cannot use energy from other players");
        }
        Match match = matchService.findMatchById(matchId);
        User user = userService.findUserById(userId);
        State state = stateService.getTurnOfPlayer(match, user);
        if (match.getRound() <= 2) {
            throw new UnableToUseEnergyHere(currentUser.getUsername()+ " (nor anybody) cannot use energy before round 3");
        } else if (!match.getMatchOrder().get(match.getTurn()).equals(user)) {
            throw new UnableToUseEnergyHere(currentUser.getUsername()+ " (nor anybody) cannot use energy if it's not their turn");
        } else if (state.getEnergy() <= 0) {
            throw new NotEnoughEnergy(user.getUsername(), match.getName());
        } else if (state.getEnergyType()!=null) {
            throw new UnableToUseEnergyHere(currentUser.getUsername()+ " (nor anybody) cannot use two types of energy in the same turn");
        }
        EnergyType energyTypeParsed = null;
        try {
            energyTypeParsed = EnergyType.valueOf(energyType);
        } catch (IllegalArgumentException e){
            throw new UnableToUseEnergyHere(currentUser.getUsername()+" tried to use an unexistent type of energy");
        }
        if (energyTypeParsed.equals(EnergyType.EXTRA_GAS)) {
            cardService.createNewCard(match, user);
        } else {
            if (!(energyTypeParsed.equals(EnergyType.ACCELERATION) || energyTypeParsed.equals(EnergyType.BRAKE))) {
                List<Card> allCardsPlaced = cardService.getAllCards(match, true);
                Integer boardSize = match.getBoardSize();
                Card lastPlacedCard = cardService.getLastCardPlaced(match, user, true);
                Card almostLastPlacedCard = cardService.getLastCardPlaced(match, user, false);
                if ((energyTypeParsed.equals(EnergyType.REVERSE) &&
                        !matchService.checkPossiblePositions(user, allCardsPlaced, almostLastPlacedCard, boardSize))
                        || (energyTypeParsed.equals(EnergyType.JUMP_TEAMMATE) && (!match.getMode().equals(MatchMode.COOPERATIVE)
                            || !matchService.checkPossiblePositionsForCooperative(user, allCardsPlaced, lastPlacedCard, boardSize)))) {
                    throw new UnableToUseEnergyHere(user.getUsername(), match.getName());
                }
            }
        }
        state.setEnergyType(energyTypeParsed);
        state.setEnergy(state.getEnergy() - 1);
        stateService.saveState(state);
        StateDTO stateDTO = new StateDTO(state);
        log.info(user.getUsername()+" used the energy "+energyType+" in the match "+match.getName());
        return new ResponseEntity<>(stateDTO, HttpStatus.OK);
    }

}
