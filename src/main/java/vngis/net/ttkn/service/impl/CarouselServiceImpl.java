package vngis.net.ttkn.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vngis.net.ttkn.entity.Carousel;
import vngis.net.ttkn.repository.CarouselRepository;
import vngis.net.ttkn.service.CarouselService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CarouselServiceImpl implements CarouselService {

    private final CarouselRepository carouselRepository;

    @Override
    public List<Carousel> findAllByStatusOrderBySeq() {
        int status = 1;
        return carouselRepository.findAllByStatusOrderBySeq(status);
    }
}
