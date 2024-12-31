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

import org.hibernate.annotations.Formula;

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
	@ManyToOne(optional = false)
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

	@Formula("(select count(mw.match_id) from matches_winners mw where mw.winners_id=id)")
	Integer matchesWon;

	@Formula("(select count(mp.match_id) from matches_players mp where mp.players_id=id)")
	Integer matchesPlayed;

	@Formula("(select count(ml.match_id) from matches_losers ml where ml.losers_id=id)")
	Integer matchesLost;

	@ManyToMany(fetch = FetchType.LAZY)
	@JsonIgnore
	Set<User> friends;

	@ManyToMany(fetch = FetchType.LAZY)
	@JsonIgnore
	Set<User> friendRequests;

	Boolean online;

}
