package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchService {
    MatchRepository mr;

    @Autowired
    public MatchService(MatchRepository mr) {
        this.mr = mr;
    }

    @Transactional(readOnly = true)
    public List<Match> findAllWithUsername() {
        return mr.findAll();
    }

    @Transactional
    public Match saveMatch(Match match) throws DataAccessException {
        mr.save(match);
        return match;
    }

}