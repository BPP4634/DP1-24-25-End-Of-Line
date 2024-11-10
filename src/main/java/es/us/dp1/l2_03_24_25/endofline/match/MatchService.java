package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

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
    public List<Match> findAllByStatus(MatchStatus status) {
        return matchRepository.getByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Match> findByStatusEsperando() {
        return matchRepository.findByStatusEsperando();
    }

    @Transactional(readOnly = true)
    public List<Match> findWatchable() {
        return matchRepository.findWatchable();
    }

    @Transactional(readOnly = true)
    public Match findMatchById(Integer id) throws DataAccessException {
        return matchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Match", "ID", id));
    }

    @Transactional
    public Match addNewPlayer(Match match, User player) {
        Boolean isNotPlaying = findCurrentMatchOfPlayer(player).isEmpty();
        if (isNotPlaying) {
            match.getPlayers().add(player);
        } else {
            throw new MoreThanOneMatchException("No se puede unir al jugador " + player.getUsername());
        }
        return matchRepository.save(match);
    }

    @Transactional
    public void removePlayerFromMatch(Optional<Match> match, User playerToRemove, User actualPlayer) {
        if (!match.isEmpty()) {
            Match m = match.get();
            Boolean playerHasPrivileges = actualPlayer.equals(playerToRemove) || m.getCreator().equals(actualPlayer);
            System.out.println(m);
            if (playerHasPrivileges) {
                m.getPlayers().remove(playerToRemove);
                if (m.getPlayers().isEmpty() || m.getCreator().equals(playerToRemove)) {
                    matchRepository.delete(m);
                    return;
                }
                matchRepository.save(m);
            } else {
                // TODO: excepción personalizada:
                // mensaje de la excepción: "No puedes eliminar a otra persona de la partida sin
                // ser el creador"
                throw new RuntimeErrorException(null);
            }
        } else {
            throw new LessThanZeroMatch("No puedes salir de una partida si no estas en ninguna.");
        }
    }

    @Transactional(readOnly = true)
    public Optional<Match> findCurrentMatchOfPlayer(User player) {
        return matchRepository.findByPlayersIdAndEndDateIsNull(player.getId());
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
