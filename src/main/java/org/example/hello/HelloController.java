package org.example.hello;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


//This annotation marks the class as Rest Controller, so that URL can be mapped to which methods to call based on the request
@RestController
public class HelloController {

    @RequestMapping("/hello")
    public String sayHi(){
        return "Hi";
    }

//    @RequestMapping("/hello")
//    public String sayHello(){
//        return "Hello";
//    }


}
