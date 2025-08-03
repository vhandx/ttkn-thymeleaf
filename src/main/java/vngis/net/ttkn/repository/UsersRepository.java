package vngis.net.ttkn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vngis.net.ttkn.entity.Users;

public interface UsersRepository  extends JpaRepository<Users, Long> {

    Users findByUsername(String username);

}
