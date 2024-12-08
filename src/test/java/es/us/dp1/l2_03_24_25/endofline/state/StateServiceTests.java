package es.us.dp1.l2_03_24_25.endofline.state;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collection;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;

@SpringBootTest
@AutoConfigureTestDatabase
class StateServiceTests {
	@Autowired
	private StateService stateService;


}
