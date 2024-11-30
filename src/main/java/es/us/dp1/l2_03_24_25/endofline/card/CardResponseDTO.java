package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;

import es.us.dp1.l2_03_24_25.endofline.match.MatchDTO;
import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CardResponseDTO {

    @Id
    Integer id;

    Integer x;

    Integer y;

    Integer rotation;

    LocalDateTime placedDate;

    @NotNull
    MatchDTO match;

    @NotNull
    UserDTO player;

    @NotNull
    RawCard rawCard;

    String color;

    public CardResponseDTO(Card c) {
        this.id = c.getId();
        this.x = c.getX();
        this.y = c.getY();
        this.rotation = c.getRotation();
        this.placedDate = c.getPlacedDate();
        this.match = new MatchDTO(c.getMatch());
        this.player = new UserDTO(c.getPlayer());
        this.rawCard = c.getRawCard();
        this.color = c.getColor();
    }

}
