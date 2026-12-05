package com.example.ejerciciofutbol;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FutbolController {

    @GetMapping("/incio")
    public String inicio() {
        return "incio";
    }
}
