package br.com.alfaiataria;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfig.class)
@SpringBootTest()
class AlfaiatariaApiApplicationTests {

	@Test
	void contextLoads() {
	}

}
