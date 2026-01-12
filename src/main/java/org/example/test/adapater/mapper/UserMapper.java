package org.example.test.adapater.mapper;

import org.example.test.adapater.dto.UserRequest;
import org.example.test.adapater.dto.UserResponse;
import org.example.test.application.dto.input.UserInput;
import org.example.test.application.dto.output.UserOutput;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {


    public UserInput toUserInput(UserRequest userRequest){
        return new UserInput(userRequest.userId(), userRequest.date());
    }

    public UserResponse toUserResponse(UserOutput userOutput) {
        return null;
    }

//    public UserResponse toResponse(UserOutput userOutput){
//    }
}
