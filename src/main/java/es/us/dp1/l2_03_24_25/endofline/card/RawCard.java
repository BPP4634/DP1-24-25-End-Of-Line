package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "rawCards")
public class RawCard extends BaseEntity {

    List<Integer> outputs;

    Integer input;

    @Column(name = "valor")
    Integer value;
}
