package es.us.dp1.l2_03_24_25.endofline.statistic;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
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
    @NotBlank
    private String description;
    private String badgeImage;

    @NotNull
    @Min(0)
    private Double threshold;

    @Enumerated(EnumType.STRING)
    @NotNull
    Metric metric;

    public String getActualDescription() {
        return description.replace("<THRESHOLD>", String.valueOf(threshold));
    }
}
