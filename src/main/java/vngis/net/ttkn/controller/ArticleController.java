package vngis.net.ttkn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vngis.net.ttkn.entity.Articles;
import vngis.net.ttkn.service.ArticleService;

import java.util.List;


@RestController
@RequestMapping ("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping("/all")
    public ResponseEntity<List<Articles>> getAllArticles() {
        List<Articles> articles = articleService.findAll();
        return new ResponseEntity<>(articles, HttpStatus.OK);
    }


    @GetMapping("/slug/{slug}")
    public ResponseEntity<Articles> findBySlug(@PathVariable String slug) {
        return articleService.findBySlug(slug)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
