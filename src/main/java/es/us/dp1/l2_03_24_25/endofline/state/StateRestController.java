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
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidStateException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotEnoughEnergy;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.UnableToUseEnergyHere;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/states")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "States")
public class StateRestController {

    @Autowired
    private StateService stateService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @Autowired
    private CardService cardService;

    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<StateDTO> findStateOfPlayerInMatch(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        Match match = matchService.findMatchById(matchId);
        User user = userService.findUserById(userId);
        State state = stateService.getTurnOfPlayer(match, user);
        matchService.checkUserCanBeInMatch(match, user);
        if (state != null) {
            StateDTO stateDTO = new StateDTO(state);
            return new ResponseEntity<>(stateDTO, HttpStatus.OK);
        } else {
            throw new ResourceNotFoundException("The player is not in that match");
        }
    }

    @PatchMapping(value = "/matches/{matchId}/users/{userId}/energy/{energyType}")
    public ResponseEntity<StateDTO> useEnergy(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId,
            @PathVariable("energyType") String energyType) {
        User currentUser = userService.findCurrentUser();
        if (userId.equals(currentUser.getId())) {
            Match match = matchService.findMatchById(matchId);
            User user = userService.findUserById(userId);
            State state = stateService.getTurnOfPlayer(match, user);
            if (state != null && match.getRound() > 2) {
                if (state.getEnergy() > 0) {
                    state.setEnergyType(EnergyType.valueOf(energyType));
                    state.setEnergy(state.getEnergy() - 1);
                    if (state.getEnergyType().equals(EnergyType.EXTRA_GAS)) {
                        cardService.createNewCard(match, user);
                        state.setEnergyType(null);
                    } else if (!(state.getEnergyType().equals(EnergyType.ACCELERATION) ||
                                state.getEnergyType().equals(EnergyType.BRAKE))) {
                        List<Card> allCardsPlaced = cardService.getAllCards(match, true);
                        if ((state.getEnergyType().equals(EnergyType.REVERSE) &&
                            !matchService.checkPossiblePositions(match, user, allCardsPlaced, false))
                            || (state.getEnergyType().equals(EnergyType.JUMP_TEAMMATE) && (!match.getMode().equals(MatchMode.COOPERATIVE) ||
                            !matchService.checkPossiblePositionsForCooperative(match, user, allCardsPlaced)))) {
                            throw new UnableToUseEnergyHere(user.getUsername());
                        }
                    }
                    stateService.saveState(state);
                    StateDTO stateDTO = new StateDTO(state);
                    return new ResponseEntity<>(stateDTO, HttpStatus.OK);
                } else {
                    throw new NotEnoughEnergy(user.getUsername());
                }
            } else {
                throw new InvalidStateException();
            }
        } else {
            throw new AccessDeniedException();
        }
    }

}
