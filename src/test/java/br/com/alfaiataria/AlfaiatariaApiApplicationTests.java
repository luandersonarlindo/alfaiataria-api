package br.com.alfaiataria;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")
class AlfaiatariaApiApplicationTests {

	@Test
	void contextLoads() {
	}

}
