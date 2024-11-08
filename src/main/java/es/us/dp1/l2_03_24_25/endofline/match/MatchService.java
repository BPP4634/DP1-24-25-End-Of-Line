package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserRepository;

@Service
public class MatchService {

    MatchRepository matchRepository;

    UserRepository userRepository;

    @Autowired
    public MatchService(MatchRepository matchRepository, UserRepository userRepository) {
        this.matchRepository = matchRepository;
        this.userRepository = userRepository;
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
        //TODO: el método del repositorio hay que hacerlo y cambiar la condición de aquí
        //Boolean isPlaying = findCurrentMatchOfPlayer(player) != null;
        if (match.isJoinable()){ //&& !isPlaying) {
            match.getPlayers().add(player);
        } else {
            //TODO: hacer la excepción personalizada y con código de estado
            throw new RuntimeException("No se puede unir al jugador");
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