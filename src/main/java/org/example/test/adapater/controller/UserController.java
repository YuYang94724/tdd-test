package org.example.test.adapater.controller;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.test.adapater.dto.UserRequest;
import org.example.test.adapater.dto.UserResponse;
import org.example.test.adapater.mapper.UserMapper;
import org.example.test.application.dto.output.UserOutput;
import org.example.test.application.usecase.UserUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/userinfo")
@Slf4j
public class UserController {

    private final UserMapper userMapper;
    private final UserUseCase userUseCase;

    public UserController(UserMapper userMapper, UserUseCase userUseCase) {
        this.userMapper = userMapper;
        this.userUseCase = userUseCase;
    }

    @RequestMapping(value = "/single", method = RequestMethod.POST)
    public ResponseEntity<UserResponse> getUser(@RequestBody UserRequest userRequest){
        log.info("userRequest : {}", userRequest);
        UserOutput userOutput = userUseCase.getUser(userMapper.toUserInput(userRequest));

        return ResponseEntity.ok(userMapper.toUserResponse(userOutput));
    }
}
