package es.us.dp1.l2_03_24_25.endofline.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

import org.hibernate.validator.internal.util.stereotypes.Lazy;

import com.fasterxml.jackson.annotation.JsonIgnore;

import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "appusers")
public class User extends BaseEntity {

	@Column(unique = true)
	String username;

	String password;

	@NotNull
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "authority")
	Authorities authority;

	public Boolean hasAuthority(String auth) {
		return authority.getAuthority().equals(auth);
	}

	public Boolean hasAnyAuthority(String... authorities) {
		Boolean cond = false;
		for (String auth : authorities) {
			if (auth.equals(authority.getAuthority()))
				cond = true;
		}
		return cond;
	}

	@Column(columnDefinition = "integer default 0")
	Integer matchesWon = 0;

	@Column(columnDefinition = "integer default 0")
	Integer matchesPlayed = 0;

	@Column(columnDefinition = "integer default 0")
	Integer matchesLost = matchesPlayed - matchesWon;

	@ManyToMany(fetch = FetchType.LAZY)
	@JsonIgnore
	Set<User> friends;

	@ManyToMany(fetch = FetchType.LAZY)
	@JsonIgnore
	Set<User> friendRequests;

	Boolean online;

}
