package es.us.dp1.l2_03_24_25.endofline.state;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

public interface StateRepository extends CrudRepository<State, Integer> {

    //Optional<State> findByMatchIdAndPlayerId(Integer matchId, Integer playerId);


    
}
