package com.example.demo.controller;

import com.example.demo.entity.Paste;
import com.example.demo.service.PasteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.Instant;

@Controller
public class PasteViewController {
    private final PasteService service;

    public PasteViewController(PasteService service) {
        this.service = service;
    }

    @GetMapping("/p/{id}")
    public String view(@PathVariable String id, Model model) {
        Paste paste = service.get(id, Instant.now());
        model.addAttribute("content", paste.getContent());
        return "paste";
    }
}
