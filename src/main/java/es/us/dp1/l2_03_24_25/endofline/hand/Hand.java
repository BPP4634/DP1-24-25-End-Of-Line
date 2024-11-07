package es.us.dp1.l2_03_24_25.endofline.hand;

import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import es.us.dp1.l2_03_24_25.endofline.turn.Turn;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "hands")
public class Hand extends BaseEntity {

    @NotNull
    @ManyToMany
    List<Card> cardsAvailableAndPlayed;

    @NotNull
    @OneToOne
    Turn handOf;
}
