package com.bookzone.bookzone_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// @RestController = this class handles HTTP requests
// It combines @Controller + @ResponseBody
// Everything returned here becomes JSON automatically
@RestController
public class HelloController {

    // @GetMapping("/hello") means:
    // "When someone does GET http://localhost:8080/hello
    //  run this method and return the result"
    @GetMapping("/hello")
    public String hello() {
        return "Bienvenue sur Bookzone API! 📚";
    }

    @GetMapping("/status")
    public String status() {
    // A second endpoint - returns structured data
    return "Bookzone API is running! Version 1.0 - Built by Albert";
    }

    @GetMapping("/about")
    public String about(){
        return "Bookzone API | Built by Ebongue Albert | CS student Yaoundé, Cameroon 🇨🇲 | Passionate about coding and books! 📚💻 | v1.0";
    }

    @GetMapping("/contact")
    public String contact(){
        return "We are a team of paasionate developpers dedicated to creatinng powerful Library management system. Contact us at: \ndipitavice@gmail.com";
    }
}