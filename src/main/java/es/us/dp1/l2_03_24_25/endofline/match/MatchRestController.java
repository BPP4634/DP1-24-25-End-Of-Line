package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.auth.payload.response.MessageResponse;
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

    @GetMapping
    public ResponseEntity<List<Match>> findAll() {
        var res = (List<Match>) matchService.findAllWithUsername();
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Match> create(@RequestBody @Valid Match match) {
        //TODO: debería controlar que el usuario esté logueado, debe lanzar una excepción o algo así
        //controlar también que solo cree partida alguien que no tenga ya una partida creada y eso

        User creator = userService.findCurrentUser();
        MatchStatus matchStatus = MatchStatus.ESPERANDO;

        match.setCreator(creator);
        match.setPlayers(new ArrayList<>());
        match.getPlayers().add(creator);
        match.setStatus(matchStatus);
        

        Match savedMatch = matchService.saveMatch(match);
        return new ResponseEntity<>(savedMatch, HttpStatus.CREATED);
    }

    @DeleteMapping(value = "{matchId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<MessageResponse> delete(@PathVariable("matchId") Integer id) {
        RestPreconditions.checkNotNull(matchService.findMatchById(id), "Match", "ID", id);
        matchService.deleteMatch(id);
        return new ResponseEntity<>(new MessageResponse("Match delete!"), HttpStatus.OK);
    }



}
