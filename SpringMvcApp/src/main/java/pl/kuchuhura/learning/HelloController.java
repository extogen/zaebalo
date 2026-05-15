package pl.kuchuhura.learning;

import org.springframework.web.bind.annotation.GetMapping;

public class HelloController {
    @GetMapping("/hello-world")
    public String helloWorld()
    {
        return "hello_world";
    }
}
