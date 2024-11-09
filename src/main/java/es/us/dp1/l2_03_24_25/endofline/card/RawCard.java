package es.us.dp1.l2_03_24_25.endofline.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotNull;

@MappedSuperclass
public class RawCard extends BaseEntity {

    @NotNull
    String image;

    @NotNull
    List<String> outputs;

    @NotNull
    String input;

    @NotNull
    @Column(name = "valor")
    Integer value;
}
