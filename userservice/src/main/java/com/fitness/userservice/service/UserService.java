package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;

    //registering new user
    public UserResponse register(@Valid RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            //saving user all the information
            User exisitngUser  = userRepository.findByEmail(request.getEmail());

            //returning all the data from savedUser through UserResponse object
            UserResponse userResponse =  new UserResponse();
            userResponse.setId(exisitngUser.getId());
            userResponse.setKeycloakId(exisitngUser.getKeycloakId());
            userResponse.setPassword(exisitngUser.getPassword());
            userResponse.setEmail(exisitngUser.getEmail());
            userResponse.setFirstName(exisitngUser.getFirstName());
            userResponse.setLastName(exisitngUser.getLastName());
            userResponse.setCreatedAt(exisitngUser.getCreatedAt());
            userResponse.setUpdatedAt(exisitngUser.getUpdatedAt());
            return userResponse;
        }

        //getting all the data from user form in User object through user request
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setKeycloakId(request.getKeycloakId());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());

        //saving user all the information
        User savedUser  = userRepository.save(user);

        //returning all the data from savedUser through UserResponse object
        UserResponse userResponse =  new UserResponse();
        userResponse.setKeycloakId(savedUser.getKeycloakId());
        userResponse.setId(savedUser.getId());
        userResponse.setPassword(savedUser.getPassword());
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setFirstName(savedUser.getFirstName());
        userResponse.setLastName(savedUser.getLastName());
        userResponse.setCreatedAt(savedUser.getCreatedAt());
        userResponse.setUpdatedAt(savedUser.getUpdatedAt());

        return userResponse;

    }

    //getting a user profile
    public UserResponse getUserProfile(String userId) {
        //finding the user profile using id
        User user =userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        //returning all the data as response
        UserResponse userResponse =  new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setPassword(user.getPassword());
        userResponse.setKeycloakId(user.getKeycloakId());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());
        return userResponse;
    }


    public Boolean existByUserId(String userId) {
        log.info("Calling User Validation API for " + userId);
        return userRepository.existsByKeycloakId(userId);
    }
}
