package in.ahokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SbMsGreetApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbMsGreetApiApplication.class, args);
	}

}
