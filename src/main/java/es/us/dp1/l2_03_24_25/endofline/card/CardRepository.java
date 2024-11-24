package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends CrudRepository<Card, Integer> {
    
    List<Card> findAll();

    @Query("SELECT c FROM Card c WHERE :playerId = c.player.id AND :matchId = c.match.id AND c.x != null ORDER BY c.placedDate DESC LIMIT 1")
    Card findLastCardPlacedOfPlayer(Integer matchId, Integer playerId);

    @Query("SELECT c FROM Card c WHERE :matchId = c.match.id AND c.x != null")
    List<Card> findAllCardsPlacedOfMatch(Integer matchId);

    //TODO: solo se necesita el numero de cartas. Habria que meter un count, pero no me pagan lo suficiente
    @Query("SELECT c FROM Card c WHERE :playerId = c.player.id AND c.x = null")
    List<Card> findAllCardsNotPlacedOfPlayer(Integer playerId);
}
