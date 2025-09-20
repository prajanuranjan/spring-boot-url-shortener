package com.project.spring_boot_url_shortener;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

//webapp not rest api
@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Url Shortener - thymeleaf");
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
