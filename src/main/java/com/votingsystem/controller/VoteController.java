package com.votingsystem.controller;

import com.votingsystem.entity.Vote;
import com.votingsystem.service.VoteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/nominator")
public class VoteController {

    private final VoteService service;

    public VoteController(VoteService service) { this.service = service; }

    @GetMapping
    public String votingPage(HttpSession session, Model model) {
        model.addAttribute("votes", service.getAll());
        return "nominator";
    }

    @PostMapping("/vote")
    public String vote(Vote vote) {
        service.create(vote);
        return "redirect:/nominator";
    }

    @GetMapping("/delete/{id}")
    public String deleteVote(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/nominator";
    }
}
