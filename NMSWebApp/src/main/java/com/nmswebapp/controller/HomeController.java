package com.nmswebapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {
    @PostMapping("/fabrics")
    public String addFabric(@org.springframework.web.bind.annotation.ModelAttribute com.nmswebapp.model.Fabric fabric) {
        fabricRepository.save(fabric);
        return "redirect:/fabrics";
    }
    @Autowired
    private com.nmswebapp.repository.FabricRepository fabricRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/fabrics")
    public String fabrics(org.springframework.ui.Model model) {
        model.addAttribute("fabrics", fabricRepository.findAll());
        return "fabrics";
    }

    @GetMapping("/error")
    public String error(org.springframework.ui.Model model) {
        model.addAttribute("fabrics", fabricRepository.findAll());
        return "fabrics";
    }
}
