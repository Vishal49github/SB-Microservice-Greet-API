package in.ahokit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetRestController {

	@GetMapping("/")
	public String greetMessage() {
		return "Good Morning";
	}
}
