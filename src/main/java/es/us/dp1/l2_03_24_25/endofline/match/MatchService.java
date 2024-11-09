package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.LessThanZeroMatch;
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class MatchService {

    MatchRepository matchRepository;

    @Autowired
    public MatchService(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    @Transactional(readOnly = true)
    public List<Match> findAll() {
        return (List<Match>) matchRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Match findMatchById(Integer id) throws DataAccessException {
        return matchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Match", "ID", id));
    }

    @Transactional
    public Match addNewPlayer(Match match, User player){
        Boolean isNotPlaying = findCurrentMatchOfPlayer(player).isEmpty();
        if (isNotPlaying) {
            match.getPlayers().add(player);
        } else {
            throw new MoreThanOneMatchException("No se puede unir al jugador "+player.getUsername());
        }
        return matchRepository.save(match);
    }

    @Transactional
    public Match exitGame(User player){
        List<Match> possibleMatch = findCurrentMatchOfPlayer(player);
        Match match;
        if (!possibleMatch.isEmpty()) {
            match=possibleMatch.get(0);
            match.getPlayers().remove(player);
        } else {
            throw new LessThanZeroMatch("No puedes salir de una partida si no estas en ninguna. ERROR MUY RARO");
        }
        return matchRepository.save(match);
    }

    @Transactional(readOnly = true)
    public List<Match> findCurrentMatchOfPlayer(User player){
        return matchRepository.findMatchActuallyPlayingByPlayerId(player.getId());
    }

    @Transactional
    public Match saveMatch(Match match) throws DataAccessException {
        return matchRepository.save(match);
    }

    @Transactional
    public void deleteMatch(Integer id) throws DataAccessException {
        Match toDelete = findMatchById(id);
        matchRepository.delete(toDelete);
    }

}