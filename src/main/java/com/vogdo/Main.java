package com.vogdo;

//import com.vogdo.model.AccountStatus;
//import com.vogdo.model.AccountType;
//import com.vogdo.model.BankAccount;
//import com.vogdo.model.BankDirector;

import com.vogdo.model.AccountStatus;
import com.vogdo.model.AccountType;
import com.vogdo.model.BankAccount;
import com.vogdo.repository.AccountRepositoryImpl;
import com.vogdo.util.JsonSerializer;

import java.io.IOException;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) throws IOException {
        JsonSerializer<BankAccount> bankAccountJsonSerializer=new JsonSerializer<>();
        AccountRepositoryImpl accountRepository =AccountRepositoryImpl.getInstance();
        for (int i = 0; i <10 ; i++){
            new Thread(()->{
                accountRepository.populateData();
            }).start();
        }
        System.out.println("Tape a character:");
        System.in.read();

        //accountRepository.populateData();
        //List<BankAccount> bankAccounts = accountRepository.findAll();
        List<BankAccount> bankAccounts = accountRepository.searchAccounts(bankAccount -> (bankAccount.getStatus().equals(AccountStatus.ACTIVATED)) && (bankAccount.getBalance()>1000));
        //bankAccounts.stream().map(acc->bankAccountJsonSerializer.toJson(acc)).forEach(System.out::println);
        bankAccounts.stream().map(bankAccountJsonSerializer::toJson).forEach(System.out::println);

        /*
        System.out.println("======================");
        BankAccount account = accountRepository.findById(1L).orElse(null);
        if (account!=null) {
            System.out.println(bankAccountJsonSerializer.toJson(account));
        }*/



//        BankAccount account2=new BankAccount(3L, 21000,"MAD",AccountType.SAVINGS_ACCOUNT,AccountStatus.CREATED);
//
//        System.out.println(account2);
//
//        BankAccount account = new BankAccount();
//        account.setAccountId(2L);
//        account.setType(AccountType.SAVINGS_ACCOUNT);
//        account.setBalance(50000);
//        account.setStatus(AccountStatus.CREATED);
//        account.setCurrency("MAD");
//
//        System.out.println(account);
//
//        BankAccount bankAccount = BankDirector.accountBuilder()
//                .accountId(1L)
//                .currency("MAD")
//                .status(AccountStatus.CREATED)
//                .type(AccountType.SAVINGS_ACCOUNT)
//                .balance(70000.00)
//                .build();
//
//
//        System.out.println(bankAccount.toString());
    }
}