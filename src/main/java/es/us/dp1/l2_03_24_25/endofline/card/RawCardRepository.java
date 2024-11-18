package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RawCardRepository extends CrudRepository<RawCard, Integer> {
    
    List<RawCard> findAll();
}
