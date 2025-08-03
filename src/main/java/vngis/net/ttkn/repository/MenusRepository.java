package vngis.net.ttkn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vngis.net.ttkn.entity.Menus;

import java.util.List;

public interface MenusRepository extends JpaRepository<Menus, Long> {

    List<Menus> findAllByStatusIs(int status);

}