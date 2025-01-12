package es.us.dp1.l2_03_24_25.endofline.statistic;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.BadRequestException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/achievements")
@SecurityRequirement(name = "bearerAuth")
@Slf4j
@Tag(name = "Achievements", description = "The Achievements management API")
public class AchievementRestController {
    
    private final AchievementService achievementService;

	private final UserService userService;

	private final String ADMIN = "ADMIN";

    @Autowired
	public AchievementRestController(AchievementService achievementService, UserService userService) {
		this.achievementService = achievementService;
		this.userService = userService;
	}

	@Operation(
		summary = "Retrieve a list of achievements",
		description = "Get a list of all the achievements of the game.")
    @GetMapping
	public ResponseEntity<List<Achievement>> findAll() {
		return new ResponseEntity<>((List<Achievement>) achievementService.getAchievements(), HttpStatus.OK);
	}

	@Operation(
		summary = "Retrieve an achievement by id",
		description = "Get an achievement specifying their id")
	@GetMapping("/{id}")
	public ResponseEntity<Achievement> findAchievement(@PathVariable("id") int id){
		Achievement achievementToGet=achievementService.getAchievementById(id);
		if(achievementToGet==null)
			throw new ResourceNotFoundException("Achievement with id "+id+" not found!");
		return new ResponseEntity<Achievement>(achievementToGet, HttpStatus.OK);
	}

	@Operation(
		summary = "Create an achievement",
		description = "Create a new achievement given its properties. "+
		"This operation must be performed by a user authenticated as a Admin.")
	@PostMapping
	public ResponseEntity<Achievement> createAchievement(@RequestBody @Valid Achievement newAchievement, BindingResult br){ 
		Achievement result=null;
		User user = userService.findCurrentUser();
		if (!user.hasAuthority(ADMIN)) {
			throw new AccessDeniedException("Only an admin can create achievements, and "+user.getUsername()+" isn't one.");
		} else if(br.hasErrors()) {
			throw new BadRequestException(br.getAllErrors());
		}
		result=achievementService.saveAchievement(newAchievement);
		log.info(user.getUsername()+" created an achievement");
		return new ResponseEntity<>(result,HttpStatus.CREATED);	
	}

	@Operation(
		summary = "Modify an achievement",
		description = "Modify an achievement given its id and properties. "+
		"This operation must be performed by a user authenticated as a Admin.")
	@PutMapping("/{id}")
	public ResponseEntity<Void> modifyAchievement(@RequestBody @Valid Achievement newAchievement, BindingResult br,@PathVariable("id") int id) {
		Achievement achievementToUpdate=this.findAchievement(id).getBody();
		User user = userService.findCurrentUser();
		if (!user.hasAuthority(ADMIN)) {
			throw new AccessDeniedException("Only an admin can modify achievements, and "+user.getUsername()+" isn't one.");
		} else if(br.hasErrors())
			throw new BadRequestException(br.getAllErrors());		
		else if(newAchievement.getId()==null || !newAchievement.getId().equals(id))
			throw new BadRequestException("Achievement id is not consistent with resource URL:"+id);
		else{
			BeanUtils.copyProperties(newAchievement, achievementToUpdate, "id");
			achievementService.saveAchievement(achievementToUpdate);
		}
		log.info(user.getUsername()+" modified the achievement with id "+id);			
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@Operation(
		summary = "Delete an achievement",
		description = "Delete an achievement given its id. "+
		"This operation must be performed by a user authenticated as a Admin.")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteAchievement(@PathVariable("id") int id){
		User user = userService.findCurrentUser();
		if (!user.hasAuthority(ADMIN)) {
			throw new AccessDeniedException("Only an admin can delete achievements, and "+user.getUsername()+" isn't one.");
		}
		findAchievement(id);
		achievementService.deleteAchievementById(id);
		log.info(user.getUsername()+" deleted the achievement with id "+id);			
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
}
