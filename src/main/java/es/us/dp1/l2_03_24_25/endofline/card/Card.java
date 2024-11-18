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

    public Card() {

    }

    public Card(String color, int y, int x, int rotation, RawCard card) {
        this.color = color;
        this.x = x;
        this.y = y;
        this.rotation = rotation;
        this.rawCard = card;
    }

    @NotNull
    String color;

    Integer x;

    Integer y;

    Integer rotation;

    @NotNull
    @ManyToOne
    RawCard rawCard;
}
