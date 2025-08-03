package vngis.net.ttkn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vngis.net.ttkn.entity.Articles;
import vngis.net.ttkn.service.ArticleService;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class IndexController {

    private final ArticleService articleService;

    @GetMapping("/")
    public String homePage(Model model) {
        List<Articles> articles = articleService.findAll();

        model.addAttribute("articles", articles);
        model.addAttribute("currentUri", "/");

        return "index";
    }

    @GetMapping("/index")
    public String indexPage(Model model) {
        List<Articles> articles = articleService.findAll();
        model.addAttribute("articles", articles);
        model.addAttribute("currentUri", "/");

        return "index";
    }


    @GetMapping("/map")
    public String aboutPage(Model model) {
        model.addAttribute("currentUri", "/map");
        return "map";
    }

    @GetMapping("/data")
    public String updatePage(Model model) {
        model.addAttribute("currentUri", "/data");
        return "data";
    }


    @GetMapping("/contact")
    public String contactPage(Model model) {
        model.addAttribute("currentUri", "/contact");
        return "contact";
    }


    @GetMapping("/report")
    public String reportPage(Model model) {
        model.addAttribute("currentUri", "/report");
        return "report";
    }

}