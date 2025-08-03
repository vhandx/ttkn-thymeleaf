package vngis.net.ttkn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vngis.net.ttkn.entity.Articles;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Articles, Long> {

    List<Articles> findAllByOrderByCreatedDateDesc();

    Optional<Articles> findBySlug(String slug);
}