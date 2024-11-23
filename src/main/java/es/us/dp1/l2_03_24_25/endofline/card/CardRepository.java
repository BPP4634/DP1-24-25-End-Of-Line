package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends CrudRepository<Card, Integer> {
    
    List<Card> findAll();

    @Query("SELECT c FROM Card c WHERE :playerId = c.player.id AND :matchId = c.match.id ORDER BY c.placedDate DESC LIMIT 1")
    Card findLastCardPlacedOfPlayer(Integer matchId, Integer playerId);
}
