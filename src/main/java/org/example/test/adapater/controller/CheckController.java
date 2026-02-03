package org.example.test.adapater.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.test.adapater.dto.UserRequest;
import org.example.test.adapater.dto.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@Slf4j
public class CheckController {


    @RequestMapping(value = "/health", method = RequestMethod.POST)
    public ResponseEntity<UserResponse> getUser(@RequestBody UserRequest userRequest){
        log.info("health check");
        UserResponse userResponse = new UserResponse("ok123", LocalDate.now(), "check_health");
        return ResponseEntity.ok(userResponse);
    }
}
