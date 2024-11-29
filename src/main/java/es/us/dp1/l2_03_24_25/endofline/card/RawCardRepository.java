package es.us.dp1.l2_03_24_25.endofline.card;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RawCardRepository extends CrudRepository<RawCard, Integer> {
    
}
