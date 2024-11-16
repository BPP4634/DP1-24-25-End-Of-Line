package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.LessThanZeroMatch;
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheCreatorException;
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

    @Transactional(readOnly = true)
    public List<Match> findMatchesCreatedByUser(Integer userId) throws DataAccessException {
        return matchRepository.findAllMatchesCreatedByUser(userId);
    }

    @Transactional(readOnly = true)
    public List<Match> findMatchesPlayedByUser(Integer userId) throws DataAccessException {
        return matchRepository.findAllMatchesPlayedByUser(userId);
    }

    @Transactional
    public Match addNewPlayer(Match match, User player) {
        Boolean isNotPlaying = findCurrentMatchOfPlayer(player) == null;
        if (isNotPlaying) {
            match.getPlayers().add(player);
        } else {
            throw new MoreThanOneMatchException("No se puede unir al jugador " + player.getUsername());
        }
        return matchRepository.save(match);
    }

    @Transactional
    public void removePlayerFromMatch(Match match, User playerToRemove, User actualPlayer) {
        if (match != null && match.getPlayers().contains(playerToRemove)) {
            Boolean playerHasPrivileges = actualPlayer.equals(playerToRemove) || match.getCreator().equals(actualPlayer);
            if (playerHasPrivileges) {
                match.getPlayers().remove(playerToRemove);
                if (match.getPlayers().isEmpty() || match.getCreator().equals(playerToRemove)) {
                    matchRepository.delete(match);
                    return;
                } else if (match.getStatus().equals(MatchStatus.EMPEZADO)) {
                    match.getLosers().add(playerToRemove);
                    playerToRemove.setMatchesLost(playerToRemove.getMatchesLost()+1);
                }
                matchRepository.save(match);
            } else {
                throw new NotTheCreatorException(match.getName(),playerToRemove.getUsername(),actualPlayer.getUsername());
            }
        } else {
            throw new LessThanZeroMatch("No puedes salir de una partida si no estas en ninguna.");
        }
    }

    public Match startMatch(Match matchToStart, Date actualDate, User actualPlayer) {
        if (matchToStart != null) {
            if (matchToStart.getCreator().equals(actualPlayer)) {
                matchToStart.setStartDate(actualDate);
                Match matchStarted = matchRepository.save(matchToStart);
                return matchStarted;
            } else {
                throw new NotTheCreatorException(matchToStart.getName(),actualPlayer.getUsername());
            }
        } else {
            throw new LessThanZeroMatch("No puedes empezar una partida si no estás en ninguna partida");
        }
    }

    @Transactional(readOnly = true)
    public Match findCurrentMatchOfPlayer(User player) {
        Optional<Match> matchFound = matchRepository.findByPlayersIdAndEndDateIsNull(player.getId());
        return matchFound.orElse(null);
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
