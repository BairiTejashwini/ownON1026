package com.teja.age_checker;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class HelloController {
    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from Java!");
    }
    @PostMapping("/api/age-category")
public Map<String, String> ageCategory(@RequestBody Map<String, Integer> request) {
    Integer age = request.get("age");

    if (age == null || age < 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Age must be zero or greater."
        );
    }

    String category = age < 18 ? "younger"
                    : age < 65 ? "adult"
                    : "older";

    return Map.of("category", category);
}
}