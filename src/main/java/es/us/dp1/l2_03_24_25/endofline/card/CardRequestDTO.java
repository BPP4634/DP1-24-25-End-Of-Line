package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CardRequestDTO {

    @Id
    Integer id;

    Integer x;

    Integer y;

    Integer rotation;

    LocalDateTime placedDate;

    public CardRequestDTO(Card c) {
        this.id = c.getId();
        this.x = c.getX();
        this.y = c.getY();
        this.rotation = c.getRotation();
        this.placedDate = c.getPlacedDate();
    }
}
