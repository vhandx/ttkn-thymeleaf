package vngis.net.ttkn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vngis.net.ttkn.entity.Carousel;

import java.util.List;

public interface CarouselRepository extends JpaRepository<Carousel, Long> {

    List<Carousel> findAllByStatusOrderBySeq(int status);

}