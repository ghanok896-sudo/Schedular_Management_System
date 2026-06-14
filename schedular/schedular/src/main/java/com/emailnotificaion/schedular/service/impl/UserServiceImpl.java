package com.emailnotificaion.schedular.service.impl;

import com.emailnotificaion.schedular.dto.UserRequestDTO;
import com.emailnotificaion.schedular.dto.UserResponseDTO;
import com.emailnotificaion.schedular.entity.User;
import com.emailnotificaion.schedular.repository.UserRepository;
import com.emailnotificaion.schedular.service.EmailService;
import com.emailnotificaion.schedular.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    
	private final EmailService emailService;
	
    private final UserRepository userRepository;
    

    public UserServiceImpl(UserRepository userRepository,
            EmailService emailService) {
           this.userRepository = userRepository;
           this.emailService = emailService;
}

    @Override
    public UserResponseDTO registerUser(UserRequestDTO requestDTO) {

        User user = new User();

        user.setName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());

        User savedUser = userRepository.save(user);
        
        emailService.sendEmail(
                savedUser.getEmail(),
                "Welcome Email",
                "Welcome to our application",
                "WELCOME"
        );

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }
}