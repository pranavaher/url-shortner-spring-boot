package com.pranav.spring_boot_url_shortner.web.controllers;

import com.pranav.spring_boot_url_shortner.domain.entities.ShortUrl;
import com.pranav.spring_boot_url_shortner.domain.models.ShortUrlDto;
import com.pranav.spring_boot_url_shortner.domain.services.ShortUrlService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

//    private final ShortUrlRepository shortUrlRepository;
//    public HomeController(ShortUrlRepository shortUrlRepository) {
//        this.shortUrlRepository = shortUrlRepository;
//    }

    private final ShortUrlService shortUrlService;
    public HomeController(ShortUrlService shortUrlService) {
        this.shortUrlService = shortUrlService;
    }

    @GetMapping("/")
    public String home(Model model) {
//        List<ShortUrl> shortUrls = shortUrlRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
//        List<ShortUrl> shortUrls = shortUrlRepository.findByIsPrivateIsFalseOrderByCreatedAtDesc();
//        List<ShortUrl> shortUrls = shortUrlRepository.findPublicShortUrls();
        List<ShortUrlDto> shortUrls = shortUrlService.findPublicShortUrls();
        model.addAttribute("shortUrls", shortUrls);
        model.addAttribute("baseUrl", "http://localhost:8080");
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
