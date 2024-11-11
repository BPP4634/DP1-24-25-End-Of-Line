package es.us.dp1.l2_03_24_25.endofline.user;

import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "authorities")
public class Authorities extends BaseEntity {

	// @ManyToOne
	// @JoinColumn(name = "username")
	// User user;

	// @Enumerated(EnumType.STRING)
	@Column(length = 20)
	String authority;

}
