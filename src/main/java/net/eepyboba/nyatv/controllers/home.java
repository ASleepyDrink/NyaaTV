package net.eepyboba.nyatv.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class home {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("appName", "NyaTV Database");
        return "index";
    }

}
