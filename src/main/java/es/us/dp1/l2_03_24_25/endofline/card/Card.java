package es.us.dp1.l2_03_24_25.endofline.card;

import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cards")
public class Card extends BaseEntity {

    @NotNull
    String color;

    String location;

    String rotation;

    @NotNull
    @ManyToOne
    RawCard rawCard;
}
