package com.votingsystem.controller;

import com.votingsystem.entity.AwardCategory;
import com.votingsystem.service.AwardCategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/awards")
public class AwardCategoryController {

    private final AwardCategoryService service;

    public AwardCategoryController(AwardCategoryService service) { this.service = service; }

    @GetMapping
    public String listAwards(Model model) {
        model.addAttribute("categories", service.getAll());
        return "awards";
    }

    @PostMapping("/create")
    public String create(AwardCategory category) {
        service.create(category);
        return "redirect:/awards";
    }

    @PostMapping("/update")
    public String update(AwardCategory category) {
        service.update(category);
        return "redirect:/awards";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/awards";
    }
}
