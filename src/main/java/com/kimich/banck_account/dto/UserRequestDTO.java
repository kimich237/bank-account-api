package com.kimich.banck_account.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDTO (
     @NotBlank(message = "veillez saisir un nom")
     String firstName,

     @NotBlank(message = "veillez saisir un nom")
     String lastName,

     @Email(message = "entrez une email valide")
     String email,

     
     String password
){}



 