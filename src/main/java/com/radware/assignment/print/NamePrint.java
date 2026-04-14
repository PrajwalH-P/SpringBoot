package com.radware.assignment.print;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class NamePrint {



    @GetMapping("/static")
    public String staticNamePrint(){
        return "Hello Prajwal, Welcome to the Spring Boot!!";
    }

    @GetMapping("/path/{name}")
    public String  pathParameter(@PathVariable("name") String name){
        return "Hello" +name+ ", Welcome to the Spring Boot!!";
    }

    @GetMapping("/request")
    public String requestParameter(@RequestParam("name") String name){
        return "Hello "+name+ ",Welcome to the Spring Boot";
    }

    @PostMapping("/requestbody")
    public String requestBody(@RequestBody NameRequest name){
        return "Hello "+name.getName()+" , Welcome to the Spring Boot";
    }

}

