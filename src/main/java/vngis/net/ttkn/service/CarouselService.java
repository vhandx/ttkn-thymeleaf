package vngis.net.ttkn.service;

import org.springframework.cache.annotation.Cacheable;
import vngis.net.ttkn.entity.Carousel;

import java.util.List;

public interface CarouselService {

    @Cacheable("carousels")
    List<Carousel> findAllByStatusOrderBySeq();

}
