package com.devopsproject.springdevopsproject.contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class Controller{

    
    @GetMapping("/check")
    public String check(){
        return "Api is working properly";
    }
}
