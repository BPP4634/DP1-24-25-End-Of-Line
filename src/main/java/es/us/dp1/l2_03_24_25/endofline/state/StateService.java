package es.us.dp1.l2_03_24_25.endofline.state;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardRepository;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidStateException;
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
    public void startTurnOfPlayer(Match match, User player) {
        Optional<State> opState = stateRepository.findByMatchIdAndPlayerId(match.getId(), player.getId());
        if (opState.isPresent()) {
            State state = opState.get();
            state.setStartTime(LocalDateTime.now());
            stateRepository.save(state);
        }
    }

    public void saveServiceOfPlayerInMatch(User player, Match matchToStart) {
        State s = new State(3, null, player, matchToStart, null);
        stateRepository.save(s);
    }

    @Transactional(readOnly = true)
    public State getTurnOfPlayer(Match match, User player) {
        Optional<State> opState = stateRepository.findByMatchIdAndPlayerId(match.getId(), player.getId());
        return opState.isPresent() ? opState.get() : null;
    }

    public Integer validateSelectedEnergy(State state, Integer maxNumberOfCardsToPlace, Match match, User player) {
        EnergyType energyType = state.getEnergyType();
        if (state.getEnergy() > 0) {
            if (energyType != null) {
                switch (energyType) {
                    case ACCELERATION:
                        maxNumberOfCardsToPlace += 1;
                        break;
                    case BRAKE:
                        maxNumberOfCardsToPlace -= 1;
                        break;
                    case REVERSE:
                        Card lastCardPlaced = cardRepository.findLastCardPlacedOfPlayer(match.getId(), player.getId());
                        cardRepository.delete(lastCardPlaced);
                        break;
                    case EXTRA_GAS:
                        break;
                }
                state.setEnergy(state.getEnergy() - 1);
                state.setEnergyType(null);
                stateRepository.save(state);
            }
        } else {
            throw new InvalidStateException();
        }
        return maxNumberOfCardsToPlace;
    }

}
