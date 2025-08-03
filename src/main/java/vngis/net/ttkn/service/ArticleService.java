package vngis.net.ttkn.service;

import vngis.net.ttkn.entity.Articles;

import java.util.List;
import java.util.Optional;


public interface ArticleService {

    List<Articles> findAll();

    Optional<Articles> findBySlug(String slug);
}
