package com.example;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/items")
    public List<DemoItem> listItems() {
        return List.of(
            new DemoItem(1, "First"),
            new DemoItem(2, "Second")
        );
    }

    public record DemoItem(int id, String name) {
    }
}
