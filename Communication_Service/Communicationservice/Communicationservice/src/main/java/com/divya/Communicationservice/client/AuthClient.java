package com.divya.Communicationservice.client;

import com.divya.Communicationservice.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(name = "auth-service", url = "http://localhost:9093")
public interface AuthClient {
    @GetMapping("/users/all")
    List<UserDTO> getAllUsers(
            @RequestHeader("Authorization") String token
    );

}
