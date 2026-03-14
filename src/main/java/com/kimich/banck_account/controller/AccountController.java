package com.kimich.banck_account.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kimich.banck_account.dto.AccountRequestDTO;
import com.kimich.banck_account.dto.AccountResponseDTO;
import com.kimich.banck_account.service.AccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping ("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService){

        this.accountService = accountService ;
    }


   
   public String getMethodName(@RequestParam String param) {
       return new String();
   }
   
   @GetMapping
    List <AccountResponseDTO> getAllAccount(){
        
        return accountService.getAllAccount();
        
    }



    @GetMapping("/{id}")
    AccountResponseDTO getAccountById ( @PathVariable UUID id ){
        return accountService.getAccountById(id);

    }




    @PostMapping
    AccountResponseDTO createAccount(@RequestBody AccountRequestDTO account){
        return accountService.createAccount(account);
    }



    

}
