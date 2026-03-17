package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Url;
import com.example.demo.repository.UrlRepository;

@Controller
public class UrlController {

    @Autowired
    UrlRepository repo;

    @GetMapping("/")
    public String home(Model model) {

        List<Url> urls = repo.findAll();
        model.addAttribute("urls", urls);

        // for chart
        List<Integer> clicks = urls.stream()
                .map(Url::getClicks)
                .toList();

        model.addAttribute("clickData", clicks);

        return "index";
    }

    @PostMapping("/shorten")
    public String shorten(@RequestParam String originalUrl) {

        String code = UUID.randomUUID().toString().substring(0,6);

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(code);
        url.setClicks(0);

        repo.save(url);

        return "redirect:/";
    }

    @GetMapping("/{code}")
    public String redirect(@PathVariable String code) {

        Url url = repo.findByShortCode(code);

        if(url != null){
            url.setClicks(url.getClicks()+1);
            repo.save(url);
            return "redirect:" + url.getOriginalUrl();
        }

        return "redirect:/";
    }
}