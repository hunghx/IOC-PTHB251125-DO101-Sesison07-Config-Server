package ra.edu.serviceb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class AppController {
    @Value("${app.title}")
    private String title;
    @GetMapping
    public String test(){
        return "App Title: " + title;
    }
}
