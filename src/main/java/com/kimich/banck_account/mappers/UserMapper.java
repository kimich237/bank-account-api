package com.kimich.banck_account.mappers;

import org.springframework.stereotype.Component;

import com.kimich.banck_account.dto.UserRequestDTO;
import com.kimich.banck_account.dto.UserResponseDTO;
import com.kimich.banck_account.entity.User;

@Component
public class UserMapper {

    public User toEntity(UserRequestDTO req){
        User user = new User();
        user.setPassword(req.password());
        user.setEmail(req.email());
        user.setFirstName(req.firstName());
        user.setLastName(req.lastName());
        return user;

    }

    public UserResponseDTO toResponse(User userDB){

        UserResponseDTO userResponse = new UserResponseDTO();

     userResponse.setId(userDB.getId());
     userResponse.setFirstName(userDB.getFirstName());
     userResponse.setLastName(userDB.getLastName());
     userResponse.setEmail(userDB.getEmail());
     userResponse.setCreateAt(userDB.getCreateAt());
     userResponse.setUpdateAt(userDB.getUpdateAt());

     return userResponse;


    }

}
