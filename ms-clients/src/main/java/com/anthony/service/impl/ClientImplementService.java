package com.anthony.service.impl;

import com.anthony.client.UsersFeignClient;
import com.anthony.entity.Client;
import com.anthony.entity.Users;
import com.anthony.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class ClientImplementService implements ClientService {
    @Autowired
    public UsersFeignClient usersFeignClient;

    @Override
    public List<Client> findAll() {
        List<Users> usersList = usersFeignClient.allUsers();

        return usersList.stream()
                .map(user -> new Client(
                        user.id(),
                        user.dni(),
                        user.nombres(),
                        user.apellidos(),
                        generateUsername(user.nombres(), user.apellidos()),
                        generateRandomPassword(),
                        user.port()
                ))
                .collect(Collectors.toList());
    }
    private String generateUsername(String nombres, String apellidos) {
        return (nombres + "." + apellidos).toLowerCase().replace(" ", "");
    }

    private String generateRandomPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 8; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
