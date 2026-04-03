package demo.bai1.springwebmvc_hello.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = {"/","/home"})
public class HomeController {

    @GetMapping
    public String home(){
        return "home";
    }

//    @GetMapping("/display")
//    public String display(){
//        return "listProduct";
//    }

}
