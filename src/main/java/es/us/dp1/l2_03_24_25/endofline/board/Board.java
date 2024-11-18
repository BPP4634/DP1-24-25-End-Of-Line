package es.us.dp1.l2_03_24_25.endofline.board;

import java.util.ArrayList;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "boards")
public class Board extends BaseEntity {

    @NotNull
    @OneToMany
    List<Card> cards;

    @NotNull
    Integer numPlayers;

    public Board() {

    }

    public Board(Integer numPlayers, List<Card> cards) {
        this.numPlayers = numPlayers;
        this.cards = new ArrayList<>(cards);
    }

    public Integer getBoardSize(Integer numPlayers) {
        switch (numPlayers) {
            case 2:
            case 3:
                return 7;
            case 4:
            case 5:
                return 9;
            case 6:
            case 7:
                return 11;
            default:
                return 13;
        }
    }

}
