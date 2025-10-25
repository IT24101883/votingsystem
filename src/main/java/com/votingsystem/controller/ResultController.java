package com.votingsystem.controller;

import com.votingsystem.service.ResultService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/results")
public class ResultController {

    private final ResultService service;

    public ResultController(ResultService service) { this.service = service; }

    @GetMapping
    public String resultsPage(Model model) {
        model.addAttribute("results", service.getAll());
        return "results";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/results";
    }
}
