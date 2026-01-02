package ru.practicum;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Ok from controller";
    }

    @GetMapping("/test2")
    public String test1() {
        return "Ok from controller 2";
    }
}
