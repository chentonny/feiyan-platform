package com.pkb.service;

import com.pkb.entity.User;
import java.util.List;

public interface UserService {
    User findById(Long id);
    User findByUsername(String username);
    List<User> findAll();
    boolean save(User user);
    boolean update(User user);
    boolean deleteById(Long id);
    boolean updatePassword(Long id, String password);
}
