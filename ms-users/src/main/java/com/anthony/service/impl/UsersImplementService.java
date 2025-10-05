package com.anthony.service.impl;

import com.anthony.entity.Users;
import com.anthony.repository.UsersRepository;
import com.anthony.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsersImplementService implements UsersService {
    @Autowired
    private final UsersRepository usersRepository;
    @Autowired
    private Environment environment;

    public UsersImplementService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public List<Users> findAll() {
        return ((List<Users>) usersRepository.findAll()).stream().map(users->{
            users.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return users;
        }).collect(Collectors.toList());
    }
}
