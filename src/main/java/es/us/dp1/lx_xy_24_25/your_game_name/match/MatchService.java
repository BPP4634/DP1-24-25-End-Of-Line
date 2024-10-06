package es.us.dp1.lx_xy_24_25.your_game_name.match;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchService {

    @Autowired
    private MatchRepository matchRepository;

    @Transactional(readOnly = true)
    public Iterable<Match> findAll() {
        return matchRepository.findAll();
    }

}