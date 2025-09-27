package com.example.complaint_app.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.complaint_app.model.Complaint;
import com.example.complaint_app.service.ComplaintService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/complaints")
public class ComplaintController {

    private final ComplaintService svc;

    public ComplaintController(ComplaintService svc) {
        this.svc = svc;
    }

    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Wifi", "Maintenance", "Mess");
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "complaint/form";
    }

    @PostMapping
    public String submit(@Valid @ModelAttribute("complaint") Complaint complaint, BindingResult br) {
        if (br.hasErrors()) {
            return "complaint/form";
        }
        svc.submit(complaint);
        return "redirect:/complaints";
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", svc.list());
        return "complaint/list";
    }
}


