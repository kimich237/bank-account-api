package com.kimich.banck_account.dto;

import java.util.UUID;

public record AccountResponseDTO(
    UUID id,
    String number,
    String type,
    double balance,
    String fullNAme  
) {

}
