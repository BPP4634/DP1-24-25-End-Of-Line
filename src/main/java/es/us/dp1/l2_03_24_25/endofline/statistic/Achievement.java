package es.us.dp1.l2_03_24_25.endofline.statistic;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import es.us.dp1.l2_03_24_25.endofline.model.NamedEntity;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "achievements")
public class Achievement extends NamedEntity {
    private String description;
    private String badgeImage;

    @NotNull
    @Min(0)
    private Integer threshold;

    @Enumerated(EnumType.STRING)
    @NotNull
    Metric metric;

    private String parseSeconds(Integer elem) {
        String res = "";
        if (elem > 60 * 60) {
            res += (int) Math.floor(elem / (60 * 60)) + " hours";
            res += elem % (60 * 60) > 0 ? ", " + elem % (60 * 60) % 60 + " minutes" : "";
            res += elem % 60 > 0 ? " and " + elem % (60) + " seconds" : "";
        } else if (elem.equals(60 * 60)) {
            res += "1 hour";
        } else if (elem > 60) {
            res += (int) Math.floor(elem / 60) + " minutes";
            res += elem % 60 > 0 ? " and " + elem % (60) + " seconds" : "";
        } else if (elem.equals(60)) {
            res += "1 minute";
        } else {
            res += elem + " seconds";
        }
        return res;
    }

    public String getActualDescription() {
        String result = description;
        if (description == null || description.equals("")) {
            switch (metric) {
                case GAMES_PLAYED:
                    result = String.format("Play %d match%s or more", threshold, threshold > 1 ? "es" : "");
                    break;
                case VICTORIES:
                    result = String.format("Win %d match%s or more", threshold, threshold > 1 ? "es" : "");
                    break;
                case TOTAL_PLAY_TIME:
                    result = String.format("Play a total of %s", parseSeconds(threshold));
                    break;
                case SPECTATOR:
                    result = String.format("Espectate %d match%s or more", threshold, threshold > 1 ? "es" : "");
                    break;
                case IN_GAME:
                    result = String.format("Finish a match in less than %s", parseSeconds(threshold));
                    break;
                case ENERGY_USED:
                    result = String.format("Use %d energy point%s or more", threshold, threshold > 1 ? "s" : "");
                    break;
                case CARDS_PLACED:
                    result = String.format("Place %d card%s or more", threshold, threshold > 1 ? "s" : "");
                    break;
                default:
                    result = "If you see this on the app, tell Bea";
            }
        }
        return result;
    }
}
