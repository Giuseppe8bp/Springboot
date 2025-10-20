package com.example.demo_webapp;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class HelloWorldController {


    @RequestMapping(method= RequestMethod.GET, path = "/helloWorld")

    public String HelloWorld() {
        return "Hello World2!";
    }
    @GetMapping(path = "/ciao/{id}")

    public User ciao(
            @PathVariable long id,
            @RequestParam String nome,
            @RequestParam String provincia) {
        return new User(id,nome, provincia);
    }

}
