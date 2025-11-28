package com.example.baitap2.controller;

import com.example.baitap2.model.Comment;
import com.example.baitap2.service.ICommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CommentController {

    @Autowired
    private ICommentService service;

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(name = "page", defaultValue = "1") int page,
                       @RequestParam(name = "size", defaultValue = "3") int size) {
        if (page < 1) page = 1;
        int pageIndex = page - 1;

        Page<Comment> p = service.today(pageIndex, size);
        model.addAttribute("comments", p.getContent());

        long total = p.getTotalElements();
        int totalPages = p.getTotalPages();
        if (totalPages < 1) totalPages = 1;

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("pageSize", size);

        return "index";
    }

    @PostMapping("/comment")
    public String submit(@ModelAttribute Comment comment) {
        service.save(comment);
        return "redirect:/";
    }

    @GetMapping("/like/{id}")
    public String like(@PathVariable Long id) {
        service.like(id);
        return "redirect:/";
    }
}
