package com.ganado.auth.client;

import com.ganado.auth.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "user-service", url = "http://localhost:8081")
public interface UserClient {

    @PostMapping("/users")
    User createUser(@RequestBody User user);

    @GetMapping("/users/email/{email}")
    User getByEmail(@PathVariable String email);
}
