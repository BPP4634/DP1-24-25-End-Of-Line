package es.us.dp1.l2_03_24_25.endofline.state;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        // Formato de ejemplo: localhost:8000/api/v1/cards/200/12
        return new ResponseEntity<>(state, HttpStatus.OK);
    }

    @PatchMapping(value = "/matches/{matchId}/users/{userId}/energy/{energyType}")
    public ResponseEntity<State> useEnergy(
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId,
            @PathVariable("energyType") String energyType) {
        Match match = matchService.findMatchById(matchId);
        User user = userService.findUserById(userId);
        State state = stateService.getTurnOfPlayer(match, user);
        state.setEnergyType(EnergyType.valueOf(energyType));
        return new ResponseEntity<>(state, HttpStatus.OK);
    }

}
