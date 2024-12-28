package es.us.dp1.l2_03_24_25.endofline.match.payload;

import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMatch {

    @NotNull
    @NotBlank
    String name;

    @NotNull
    @Min(2)
    Integer maxPlayers;

    @NotNull
    MatchMode mode;

    List<String> matchGuests;
}
