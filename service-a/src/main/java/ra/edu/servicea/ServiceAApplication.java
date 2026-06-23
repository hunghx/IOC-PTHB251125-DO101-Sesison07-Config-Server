package ra.edu.servicea;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ServiceAApplication {
    @Value("${app.title}")
    private String title;

    public static void main(String[] args) {
        SpringApplication.run(ServiceAApplication.class, args);
    }
    @GetMapping
    public String test(@Value("${app.title}") String title){
        return "App Title: " + title;
    }


}
