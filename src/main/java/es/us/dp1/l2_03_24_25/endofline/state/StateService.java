package es.us.dp1.l2_03_24_25.endofline.state;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class StateService {

    StateRepository stateRepository;

    @Autowired
    public StateService(StateRepository stateRepository) {
        this.stateRepository=stateRepository;
    }

    @Transactional
    public void startTurnOfPlayer(Match match, User player) {
        stateRepository.save(new State(3,LocalDateTime.now(),player,match));
    }


    
}
