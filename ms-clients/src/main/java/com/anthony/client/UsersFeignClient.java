package com.anthony.client;

import com.anthony.entity.Users;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
@FeignClient(name = "ms-users")
public interface UsersFeignClient {
    @GetMapping("/api/users")
    List<Users> allUsers();
}
