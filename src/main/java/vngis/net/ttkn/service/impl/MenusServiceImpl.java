package vngis.net.ttkn.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vngis.net.ttkn.entity.Menus;
import vngis.net.ttkn.repository.MenusRepository;
import vngis.net.ttkn.service.MenusService;

import java.util.List;


@Service
@RequiredArgsConstructor
public class MenusServiceImpl implements MenusService {

    private final MenusRepository menusRepository;

    @Override
    public List<Menus> findAllByStatusIs() {
        int status = 1;
        return menusRepository.findAllByStatusIs(status);
    }
}
