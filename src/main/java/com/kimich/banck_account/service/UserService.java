package com.kimich.banck_account.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kimich.banck_account.Utils.AppConstants;
import com.kimich.banck_account.dto.UserRequestDTO;
import com.kimich.banck_account.dto.UserResponseDTO;
import com.kimich.banck_account.entity.User;
import com.kimich.banck_account.exceptions.NotFoundApiException;
import com.kimich.banck_account.mappers.UserMapper;
import com.kimich.banck_account.repository.UserRepository;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }



    public List<UserResponseDTO> getAllUsers(){

         List<User> users  = userRepository.findAll();

          List < UserResponseDTO> userResponseDTOS = users.stream().map(userMapper::toResponse).toList();
        return userResponseDTOS;

    }




    public UserResponseDTO createUser(UserRequestDTO req){

     User user = userMapper.toEntity(req);
        User Newuser = userRepository.save(user);
        return userMapper.toResponse(Newuser);
         
    }


    

    public void deleteUser (Long id){

     userRepository.findById(id).orElseThrow(()-> new  NotFoundApiException(AppConstants.CATHEGORIE, AppConstants.ID,id));
     userRepository.deleteById(id);
    }



    public UserResponseDTO getUserDetails(Long id){
     User userDB = userRepository.findById(id).orElseThrow(()->new  NotFoundApiException(AppConstants.CATHEGORIE, AppConstants.ID,id));
        return userMapper.toResponse(userDB);
    }



     
    public UserResponseDTO updateUser (UserRequestDTO reqUp, Long id){

        User user = userRepository.findById(id).orElseThrow(()-> new  NotFoundApiException(AppConstants.CATHEGORIE, AppConstants.ID,id));
        user.setFirstName(reqUp.firstName());
        user.setLastName(reqUp.lastName());
        user.setEmail(reqUp.email());
        user.setPassword(reqUp.password());
        userRepository.save(user);
     return userMapper.toResponse(user);

    } 


     public UserResponseDTO updatePatchUser (UserRequestDTO reqUp, Long id){

        User user = userRepository.findById(id).orElseThrow(()-> new  NotFoundApiException(AppConstants.CATHEGORIE, AppConstants.ID,id));
        user.setFirstName(reqUp.firstName());
        user.setLastName(reqUp.lastName());
        user.setEmail(reqUp.email());
        user.setPassword(reqUp.password());
        userRepository.save(user);
     return userMapper.toResponse(user);

     }

    }