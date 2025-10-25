package com.votingsystem.controller;

import com.votingsystem.entity.Notification;
import com.votingsystem.service.NotificationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) { this.service = service; }

    @GetMapping
    public String notificationsPage(Model model) {
        model.addAttribute("notifications", service.getAll());
        return "notifications";
    }

    @PostMapping("/create")
    public String create(Notification notification) {
        service.create(notification);
        return "redirect:/notifications";
    }

    @PostMapping("/update")
    public String update(Notification notification) {
        service.update(notification);
        return "redirect:/notifications";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/notifications";
    }
}
