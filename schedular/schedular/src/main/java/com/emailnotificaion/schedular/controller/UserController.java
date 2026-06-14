package com.emailnotificaion.schedular.controller;

import com.emailnotificaion.schedular.dto.UserRequestDTO;
import com.emailnotificaion.schedular.dto.UserResponseDTO;
import com.emailnotificaion.schedular.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
	   private final UserService userService;
	   public UserController(UserService userService) {
	       this.userService = userService;
	   }

    @PostMapping("/register")
    public UserResponseDTO registerUser(
            @Valid @RequestBody UserRequestDTO requestDTO) {

        return userService.registerUser(requestDTO);
    }
}