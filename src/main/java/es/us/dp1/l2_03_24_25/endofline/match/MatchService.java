package es.us.dp1.l2_03_24_25.endofline.match;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchService {

    @Autowired
    private MatchRepository matchRepository;

    @Transactional(readOnly = true)
    public Iterable<MatchWithUsername> findAllWithUsername() {
        return matchRepository.findAllWithUsername();
    }

}