package es.us.dp1.l2_03_24_25.endofline.statistic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/statistics")
@Tag(name = "Statistics", description = "The Statistics management API")
@SecurityRequirement(name = "bearerAuth")
public class GlobalStatisticsRestController {

    private final GlobalStatisticsService globalStatisticsService;

    @Autowired
	public GlobalStatisticsRestController(GlobalStatisticsService globalStatisticsService) {
		this.globalStatisticsService = globalStatisticsService;
	}

    @GetMapping
	public ResponseEntity<GlobalStatistics> get() {
		return new ResponseEntity<>(globalStatisticsService.getGlobalStatistics(), HttpStatus.OK);
	}
    
}
