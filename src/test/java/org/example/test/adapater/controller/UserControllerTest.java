package org.example.test.adapater.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import org.example.test.adapater.dto.UserRequest;
import org.example.test.adapater.dto.UserResponse;
import org.example.test.adapater.mapper.UserMapper;
import org.example.test.application.dto.input.UserInput;
import org.example.test.application.dto.output.UserOutput;
import org.example.test.application.usecase.UserUseCase;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Resource
    private MockMvc mockMvc;
    @Resource
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserMapper userMapper;
    @MockitoBean
    private UserUseCase userUseCase;

    // 預期格式是 yyyyMMdd，我們測試一個錯誤的格式
    private static final String INVALID_DATE_JSON = """
        {
          "userId": "U999",
          "date": "12/09/2025"
        }
        """;

    @Test
    void getUser_all_ok() throws Exception {

        // 1. 準備輸入和輸出資料
        UserRequest request = new UserRequest("123", LocalDate.of(2025, 12, 9));
        UserInput userInput = new UserInput(request.userId(), request.date());
        UserOutput userOutput = new UserOutput("123", LocalDate.of(2025, 12, 9), "TestUser");
        UserResponse expectedResponse = new UserResponse("123", LocalDate.of(2025, 12, 9), "TestUser");

        when(userMapper.toUserInput(request)).thenReturn(userInput);

        when(userUseCase.getUser(userInput)).thenReturn(userOutput);

        when(userMapper.toUserResponse(userOutput)).thenReturn(expectedResponse);


        mockMvc.perform(request("/userinfo/single", request))
                .andExpect(MockMvcResultMatchers.status().is(200))
                .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(expectedResponse)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.userId").value(expectedResponse.userId()));
    }

    private MockHttpServletRequestBuilder request(String path, UserRequest userRequest) throws JsonProcessingException {
        return MockMvcRequestBuilders
                .post(path)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userRequest));
    }

}