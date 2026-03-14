package com.kimich.banck_account.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.kimich.banck_account.dto.AccountRequestDTO;
import com.kimich.banck_account.dto.AccountResponseDTO;
import com.kimich.banck_account.entity.Account;
import com.kimich.banck_account.entity.User;
import com.kimich.banck_account.mappers.AccountMapper;
import com.kimich.banck_account.repository.AccountRepository;
import com.kimich.banck_account.repository.UserRepository;



@Service
public class AccounServiceImpl implements AccountService {
  
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    public AccounServiceImpl(AccountRepository accountRepository, AccountMapper accountMapper, UserRepository userRepository){

        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
        this.userRepository = userRepository;
    }


    @Override
    public List<AccountResponseDTO> getAllAccount() {

        List<Account> accounts = accountRepository.findAll();
        List<AccountResponseDTO> allAccount= accounts.stream().map(accountMapper::toAccountDTO).toList() ;
        return  allAccount;
    }

    @Override

    public AccountResponseDTO getAccountById(UUID id) {
        Account account = accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accound not found:" + id));
        return accountMapper.toAccountDTO(account);
        
       
    }

    @Override
    public AccountResponseDTO createAccount(AccountRequestDTO req) {
        User  user =userRepository.findById(req.userid()).orElseThrow(()-> new RuntimeException("l'utilisateur en question n'a pas ete trouver  !!!" ));
        Account newAccount = accountMapper.toEntity(req, user);
        Account saveAccount = accountRepository.save(newAccount);
        return accountMapper.toAccountDTO(saveAccount);    
        
    }


}
