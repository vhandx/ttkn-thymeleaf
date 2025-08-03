package vngis.net.ttkn.service;

import vngis.net.ttkn.entity.Users;

public interface UsersService {

    Users findByUsername(String username);
}
