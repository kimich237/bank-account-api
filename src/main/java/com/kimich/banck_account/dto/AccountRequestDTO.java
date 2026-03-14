package com.kimich.banck_account.dto;

public record AccountRequestDTO(

    String number,
    String type,
    double balance,
    Long userid


) {

}
