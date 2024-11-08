package es.us.dp1.l2_03_24_25.endofline.card;

import es.us.dp1.l2_03_24_25.endofline.model.RawCard;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cards")
public class Card extends RawCard {

    @NotNull
    String color;

    String location;

    String rotation;
}
