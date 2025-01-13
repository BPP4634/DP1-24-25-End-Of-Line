package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends CrudRepository<Card, Integer> {

    @Query("SELECT c FROM Card c WHERE c.x IS NOT NULL ORDER BY c.placedDate")
    List<Card> findAllCardsPlaced();

    @Query("SELECT c FROM Card c WHERE :matchId = c.match.id AND c.x IS NOT NULL ORDER BY c.placedDate")
    List<Card> findAllCardsPlacedOfMatch(Integer matchId);

    @Query("SELECT c FROM Card c WHERE :matchId = c.match.id AND c.x IS NULL")
    List<Card> findAllCardsNotPlacedOfMatch(Integer matchId);

    @Query(value = "SELECT c FROM Card c WHERE :matchId = c.match.id AND :playerId = c.player.id AND c.x IS NOT NULL ORDER BY c.placedDate")
    List<Card> findAllCardsPlacedOfPlayer(Integer matchId, Integer playerId);

    @Query("SELECT c FROM Card c WHERE :matchId = c.match.id AND :playerId = c.player.id AND c.x IS NULL")
    List<Card> findAllCardsNotPlacedOfPlayer(Integer matchId, Integer playerId);

    @Query("SELECT COUNT(c) FROM Card c WHERE :matchId = c.match.id AND :playerId = c.player.id AND c.x IS NULL")
    Long findNumberOfCardsNotPlacedOfPlayer(Integer matchId, Integer playerId);

    List<Card> findByPlayerId(Integer playerId);

    List<Card> findByMatchIdAndPlayerId(Integer id, Integer id2);

}
