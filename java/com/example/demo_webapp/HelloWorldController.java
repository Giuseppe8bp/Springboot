package com.example.demo_webapp;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class HelloWorldController {


    @RequestMapping(method= RequestMethod.GET, path = "/helloWorld")

    public String HelloWorld() {
        return "Hello World2!";
    }
    @GetMapping(path = "/ciao")

    public String ciao(@RequestParam String nome, @RequestParam String provincia) {
        return "Ciao " + nome + ", com'è il tempo in " + provincia+"?";
    }

}
