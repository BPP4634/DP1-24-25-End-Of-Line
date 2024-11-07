package es.us.dp1.l2_03_24_25.endofline.match;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum MatchMode {
    @JsonProperty("battleroyale")
    BATTLEROYALE,
    @JsonProperty("cooperativo")
    COOPERATIVO;
}
