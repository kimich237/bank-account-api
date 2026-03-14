package com.kimich.banck_account.service;

import java.util.List;
import java.util.UUID;

import com.kimich.banck_account.dto.AccountRequestDTO;
import com.kimich.banck_account.dto.AccountResponseDTO;

public interface AccountService {

    public List<AccountResponseDTO> getAllAccount ();


    public  AccountResponseDTO getAccountById(UUID id);


    public  AccountResponseDTO createAccount ( AccountRequestDTO req);


}
