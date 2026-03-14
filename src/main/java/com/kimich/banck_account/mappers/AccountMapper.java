package com.kimich.banck_account.mappers;

import org.springframework.stereotype.Component;

import com.kimich.banck_account.dto.AccountRequestDTO;
import com.kimich.banck_account.dto.AccountResponseDTO;
import com.kimich.banck_account.entity.Account;
import com.kimich.banck_account.entity.User;
import com.kimich.banck_account.enums.AccountType;
import lombok.Getter;  
import lombok.Setter;
@Getter
@Setter
@Component
public class AccountMapper {

    public Account toEntity (AccountRequestDTO req, User user){
        AccountType accountType = req.type()==null ? AccountType.CURRENT : AccountType.valueOf(req.type());
        Account account = Account.builder()
        .number(req.number())
        .balance(req.balance())
        .type(accountType)
        .build();
        return account ;

        } 


    public AccountResponseDTO toAccountDTO(Account ent){
String fullname = ent.getUser().getFirstName()+" "+ent.getUser().getLastName();
     ;
      AccountResponseDTO  accountResponseDTO = new AccountResponseDTO( 
        ent.getId(),
        ent.getNumber(),
        ent.getType().name(),
        ent.getBalance(), fullname);
      
      return accountResponseDTO;
    }

}


