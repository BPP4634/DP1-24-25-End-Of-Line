package es.us.dp1.l2_03_24_25.endofline.state;

import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/states")
public class StateRestController {

    @GetMapping(value = "/matches/{matchId}/users/{userId}")
    public ResponseEntity<State> findStateOfPlayerInMatch(
        @PathVariable("matchId") Integer matchId,
        @PathVariable("userId") Integer userId){
        //TODO: hacer que devuelva todas el estado actual de un jugador en una partida
        //Formato de ejemplo: localhost:8000/api/v1/cards/200/12
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

}
