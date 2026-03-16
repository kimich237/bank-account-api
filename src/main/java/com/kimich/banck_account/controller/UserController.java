package com.kimich.banck_account.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kimich.banck_account.dto.UserRequestDTO;
import com.kimich.banck_account.dto.UserResponseDTO;
import com.kimich.banck_account.exceptions.ErrorApiResponse;
import com.kimich.banck_account.service.UserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@AllArgsConstructor
@RestController
@RequestMapping("/users")

public class UserController {

    
    private UserService userService;

    @GetMapping
    public List<UserResponseDTO>  getAllUser(){
        return userService.getAllUsers();
    }

    @PostMapping
    public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO user){
        return  userService.createUser(user);
         
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserDetails(@PathVariable Long id){
        return userService.getUserDetails(id);
    } 

   @PutMapping("/{id}")
    public UserResponseDTO updateUser(@RequestBody UserRequestDTO userUp, @PathVariable Long id){
        return userService.updateUser(userUp, id);
    }

     @PatchMapping("/{id}")
    public UserResponseDTO updatePatchUser(@RequestBody UserRequestDTO userUp, @PathVariable Long id){
        return userService.updateUser(userUp, id);
    }
    
}
