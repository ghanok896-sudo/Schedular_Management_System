package com.emailnotificaion.schedular.service;

import com.emailnotificaion.schedular.dto.UserRequestDTO;
import com.emailnotificaion.schedular.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO registerUser(UserRequestDTO requestDTO);
}