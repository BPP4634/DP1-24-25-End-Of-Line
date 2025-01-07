package es.us.dp1.l2_03_24_25.endofline.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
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

	@Formula("(SELECT COUNT(mw.match_id) FROM matches_winners mw WHERE mw.winners_id=id)")
	Integer matchesWon;

	@Formula("(SELECT COUNT(mp.match_id) FROM matches_players mp WHERE mp.players_id=id AND (SELECT m.start_date FROM matches m WHERE m.id=mp.match_id) IS NOT NULL)")
	Integer matchesPlayed;

	//No se calcula como matchesPlayed-matchesWon porque hay que tener en cuenta los empates
	@Formula("(SELECT COUNT(DISTINCT mw.match_id) FROM matches_winners mw WHERE NOT mw.winners_id=id AND mw.match_id IN (SELECT mp.match_id FROM matches_players mp WHERE mp.players_id=id) AND mw.match_id NOT IN (SELECT mw2.match_id FROM matches_winners mw2 WHERE mw2.winners_id=id))")
	Integer matchesLost;

	Set<Integer> matchesSpectated = new HashSet<>();
	
	@Formula("(SELECT SUM(3-s.energy) FROM states s WHERE s.player_id=id)")
	Integer totalEnergyUsed;

	@Formula("(SELECT COUNT(c.id) FROM cards c WHERE c.player_id=id AND c.x IS NOT NULL)")
	Integer totalCardsPlaced;

	@Column(name="totalPlayTime",columnDefinition = "long default 0")
	Long totalPlayTime = 0L;

	Long recordGameTime = 0L;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JsonIgnore
	Set<User> friends;

	@ManyToMany(fetch = FetchType.LAZY)
	@JsonIgnore
	Set<User> friendRequests;

	Boolean online;

}
