package com.votingsystem.controller;

import com.votingsystem.entity.Nomination;
import com.votingsystem.service.NominationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/nominee")
public class NominationController {

    private final NominationService service;

    public NominationController(NominationService service) { this.service = service; }

    @GetMapping
    public String nomineePage(Model model) {
        model.addAttribute("nominations", service.getAll());
        return "nominee";
    }

    @PostMapping("/register")
    public String register(Nomination nomination) {
        service.create(nomination);
        return "redirect:/nominee";
    }

    @PostMapping("/update")
    public String update(Nomination nomination) {
        service.update(nomination);
        return "redirect:/nominee";
    }

    @GetMapping("/unregister/{id}")
    public String unregister(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/nominee";
    }
}
