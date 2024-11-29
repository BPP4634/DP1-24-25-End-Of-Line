package es.us.dp1.l2_03_24_25.endofline.state;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@RestController
@RequestMapping("/api/v1/states")
public class StateRestController {

    @Autowired
    private StateService stateService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<State> findStateOfPlayerInMatch(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
            Match match = matchService.findMatchById(matchId);
            User user = userService.findUserById(userId);
            State state = stateService.getTurnOfPlayer(match, user);
            if (state!=null) {
                return new ResponseEntity<>(state, HttpStatus.OK);
            } else {
                throw new ResourceNotFoundException("The player is not in that match");
            }
    }

    @PatchMapping(value = "/matches/{matchId}/users/{userId}/energy/{energyType}")
    public ResponseEntity<State> useEnergy(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId,
            @PathVariable("energyType") String energyType) {
        User currentUser = userService.findCurrentUser();
        if (userId.equals(currentUser.getId())) {
            Match match = matchService.findMatchById(matchId);
            User user = userService.findUserById(userId);
            State state = stateService.getTurnOfPlayer(match, user);
            if (state!=null) {
                if (state.getEnergy()>0) {
                    state.setEnergyType(EnergyType.valueOf(energyType));
                    state.setEnergy(state.getEnergy()-1);
                    return new ResponseEntity<>(state, HttpStatus.OK);
                } else {
                    //TODO: excepcion personalizada
                    throw new RuntimeException();
                }
            } else {
                throw new ResourceNotFoundException("The player is not in that match");
            }
        } else {
            throw new AccessDeniedException();
        }
    }

}
