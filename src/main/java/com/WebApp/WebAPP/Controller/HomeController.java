package com.WebApp.WebAPP.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//we are telling spring boot this is not normal class its Controller for handling the HomePage
@RestController
public class HomeController {

    //this is not normal Method its handling methond for that use RequestMapping Annotations
    @RequestMapping("/")
    public String greet()
    {
        return "Welcome to Boge HOMEPAGE";
    }

    @RequestMapping("/about")
    public String About()
    {
        return "This is My first Page Hope You Like it";
    }
}
