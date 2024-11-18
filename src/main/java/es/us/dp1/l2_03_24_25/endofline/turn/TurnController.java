package es.us.dp1.l2_03_24_25.endofline.turn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/turns")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "turns")
public class TurnController {

    @Autowired
    private TurnService turnService;
    
}
