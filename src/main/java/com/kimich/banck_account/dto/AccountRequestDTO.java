package com.kimich.banck_account.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AccountRequestDTO(

    @NotBlank(message = "le champ number est obligatoire ")
    String number,

    String type,


    @NotNull(message = "veillez renseigner un momtant")
    double balance,

    
    Long userid


) {

}
