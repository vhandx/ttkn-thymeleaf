package vngis.net.ttkn.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vngis.net.ttkn.entity.Users;
import vngis.net.ttkn.repository.UsersRepository;
import vngis.net.ttkn.service.UsersService;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {


    private final UsersRepository usersRepository;

    @Override
    public Users findByUsername(String username) {

        return usersRepository.findByUsername(username);
    }
}
