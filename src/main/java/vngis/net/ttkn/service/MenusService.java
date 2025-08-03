package vngis.net.ttkn.service;

import org.springframework.cache.annotation.Cacheable;
import vngis.net.ttkn.entity.Menus;

import java.util.List;


public interface MenusService {

    @Cacheable("menus")
    List<Menus> findAllByStatusIs();

}
