package es.us.dp1.l2_03_24_25.endofline.state;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.CardRepository;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class StateService {

    StateRepository stateRepository;

    CardRepository cardRepository;

    @Autowired
    public StateService(StateRepository stateRepository, CardRepository cardRepository) {
        this.stateRepository = stateRepository;
        this.cardRepository = cardRepository;
    }

    @Transactional
    public void saveState(State state) {
        stateRepository.save(state);
    }

    @Transactional
    public List<State> getAllStatesOfPlayer(User user) {
        return stateRepository.findByPlayerId(user.getId());
    }

    @Transactional(rollbackFor = ResourceNotFoundException.class)
    public void startTurnOfPlayer(Match match, User player) {
        Optional<State> opState = stateRepository.findByMatchIdAndPlayerId(match.getId(), player.getId());
        if (opState.isPresent()) {
            State state = opState.get();
            state.setStartTime(LocalDateTime.now());
            stateRepository.save(state);
        } else {
            throw new ResourceNotFoundException("No such state");
        }
    }

    @Transactional
    public void saveServiceOfPlayerInMatch(User player, Match matchToStart) {
        State s = new State(3, null, player, matchToStart, null);
        stateRepository.save(s);
    }

    @Transactional(readOnly = true, rollbackFor = ResourceNotFoundException.class)
    public State getTurnOfPlayer(Match match, User player) {
        return stateRepository.findByMatchIdAndPlayerId(match.getId(), player.getId()).orElseThrow( () ->
            new ResourceNotFoundException("The player " + player.getUsername() + " is not in the match " + match.getName()));
    }

    @Transactional
    public Integer validateSelectedEnergy(State state, Integer maxNumberOfCardsToPlace) {
        EnergyType energyType = state.getEnergyType();
        if (energyType != null) {
            switch (energyType) {
                case ACCELERATION:
                    maxNumberOfCardsToPlace += 1;
                    break;
                case BRAKE:
                    maxNumberOfCardsToPlace -= 1;
                    break;
                default:
                    break;
            }
        }
        return maxNumberOfCardsToPlace;
    }

}
