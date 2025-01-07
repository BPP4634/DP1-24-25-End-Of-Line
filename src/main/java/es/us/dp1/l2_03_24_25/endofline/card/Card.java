package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "cards")
public class Card extends BaseEntity {

    public Card(Match match, User player, int y, int x, int rotation, RawCard card, LocalDateTime placedDate) {
        this.match = match;
        this.player = player;
        this.x = x;
        this.y = y;
        this.rotation = rotation;
        this.rawCard = card;
        this.placedDate = placedDate;
    }

    public Card(CardRequestDTO cardRequestDTO, Match match, User player) {
        this.id=cardRequestDTO.getId();
        this.match=match;
        this.player=player;
        this.x=cardRequestDTO.getX();
        this.y=cardRequestDTO.getY();
        this.rotation=cardRequestDTO.getRotation();
        this.placedDate=cardRequestDTO.getPlacedDate();
    }

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    Match match;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER)
    User player;

    Integer x;

    Integer y;

    Integer rotation;

    LocalDateTime placedDate;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER)
    RawCard rawCard;

    public String getColor() {
        if (match.getMode() == MatchMode.COOPERATIVE) {
            Double halfOfList = match.getPlayers().size() / 2.;
            return match.getPlayers().indexOf(player) < halfOfList ? "J1" : "J2";
        }
        return "J" + (match.getPlayers().indexOf(player) + 1);
    }
}
