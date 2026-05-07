package com.sourleaf.springbootrest.service;

import com.sourleaf.springbootrest.repo.UserRepo;
import com.sourleaf.springbootrest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;
    @Autowired
    private BCryptPasswordEncoder encoder;

    public User saveUser(User user)
    {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }


}
