package es.us.dp1.l2_03_24_25.endofline.auth;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.auth.payload.request.LoginRequest;
import es.us.dp1.l2_03_24_25.endofline.auth.payload.request.SignupRequest;
import es.us.dp1.l2_03_24_25.endofline.auth.payload.response.JwtResponse;
import es.us.dp1.l2_03_24_25.endofline.auth.payload.response.MessageResponse;
import es.us.dp1.l2_03_24_25.endofline.configuration.jwt.JwtUtils;
import es.us.dp1.l2_03_24_25.endofline.configuration.services.UserDetailsImpl;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.security.authentication.BadCredentialsException;

@RestController
@RequestMapping("/api/v1/auth")
@Slf4j
@Tag(name = "Authentication", description = "The Authentication API based on JWT")
public class AuthController {

	private final AuthenticationManager authenticationManager;
	private final UserService userService;
	private final JwtUtils jwtUtils;
	private final AuthService authService;

	@Autowired
	public AuthController(AuthenticationManager authenticationManager, UserService userService, JwtUtils jwtUtils,
			AuthService authService) {
		this.userService = userService;
		this.jwtUtils = jwtUtils;
		this.authenticationManager = authenticationManager;
		this.authService = authService;
	}

	@Operation(
		summary = "Authenticate user",
		description = "Sign in user. This operation can be performed by a no authenticated user"
	)
	@PostMapping("/signin")
	public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

			SecurityContextHolder.getContext().setAuthentication(authentication);
			String jwt = jwtUtils.generateJwtToken(authentication);

			UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
			List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
					.collect(Collectors.toList());

			User user = userService.findUserByUsername(userDetails.getUsername());

			if (user.getId()<=0) {
				throw new AccessDeniedException("This user is deleted");
			}

			userService.changeUserToOnline(user);
			log.info(user.getUsername() + " signed in");
			return ResponseEntity.ok()
					.body(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), roles));
		} catch (BadCredentialsException exception) {
			return ResponseEntity.badRequest().body("Bad Credentials!");
		}
	}

	@Operation(
		summary = "Validate token",
		description = "Validate token to sign in user. This operation can be performed by a no authenticated user"
	)
	@GetMapping("/validate")
	public ResponseEntity<Boolean> validateToken(@RequestParam String token) {
		Boolean isValid = jwtUtils.validateJwtToken(token);
		return ResponseEntity.ok(isValid);
	}

	@Operation(
		summary = "Register user",
		description = "Create a new user. This operation can be performed by a no authenticated user"
	)
	@PostMapping("/signup")
	public ResponseEntity<MessageResponse> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
		if (userService.existsUser(signUpRequest.getUsername()).equals(true)) {
			return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
		}
		authService.createUser(signUpRequest);
		log.info(signUpRequest.getUsername() + " was registered");
		return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
	}

	@Operation(
		summary = "Log out user",
		description = "Update user to offline status by specifying their userId. A user can only log out themselves"
	)
	@PatchMapping("/logout/{userId}")
	@SecurityRequirement(name = "bearerAuth")
	public ResponseEntity<MessageResponse> logOutUser(
			@PathVariable("userId") Integer userId) {
		User currentUser = userService.findCurrentUser();
		User user = userService.findUserById(userId);
		if (currentUser.getId().equals(user.getId())) {
			userService.changeUserToOffline(user);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot log out " + user.getUsername());
		}
		log.info(user.getUsername() + " logged out");
		return ResponseEntity.ok(new MessageResponse("User logged out successfully"));
	}

}
