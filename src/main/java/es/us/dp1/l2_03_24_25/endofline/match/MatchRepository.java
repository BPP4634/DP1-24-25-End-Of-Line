package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface MatchRepository extends CrudRepository<Match, Integer> {
    //TODO: hay que hacer este método, que dice si un usuario está jugando alguna partida
	//@Query("SELECT COUNT(m) > 0 FROM Match m, USER u WHERE m.endDate IS NULL AND u.id IN m.players.id")
	//Debe devolver una lista para que en caso de sí tener una partida en curso, tenga solo un valor
	//y en caso de que no, sea la lista vacía, ya que no se puede pasar un null del backend al frontend
	@Query("SELECT m FROM Match m WHERE m.id = 1")
	List<Match> findMatchActuallyPlayingByPlayerId(Integer playerId);
}
