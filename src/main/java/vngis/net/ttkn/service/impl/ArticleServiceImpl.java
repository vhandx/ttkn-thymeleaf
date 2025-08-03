package vngis.net.ttkn.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vngis.net.ttkn.entity.Articles;
import vngis.net.ttkn.repository.ArticleRepository;
import vngis.net.ttkn.service.ArticleService;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;


    @Override
    public List<Articles> findAll() {
        return articleRepository.findAllByOrderByCreatedDateDesc();
    }

    @Override
    public Optional<Articles> findBySlug(String slug) {
        return articleRepository.findBySlug(slug);
    }
}
