package com.jtcindia.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class AccountController {
	@Autowired
	AccountService accountService;
	
	@PostMapping("/addAccount")
	public String addAccount(@RequestBody Account acc) {
		System.out.println("AC-addAccount");
		accountService.addAccount(acc);
		String msg = "Account added successfully";
		return msg;
	}
	
	@GetMapping("/myacciybt/{accno}")
	public Account getAccountByAccNo(@PathVariable("accno") int accno) {
		System.out.println("AC- getAccountByAccno" + accno);
		Account acc =  accountService.getAccountByAccno(accno);
		return acc;
	}
	
	@PutMapping("/mydeposit")
	public void deposit(@RequestBody TxInfo txInfo) {
		System.out.println("AC-deposit");
		accountService.deposit(txInfo);
	}
	
	@PutMapping("/mywithdraw")
	public void withdraw(@RequestBody TxInfo txInfo) {
		System.out.println("AC-withdraw");
		accountService.withdraw(txInfo);
	}
	
	@DeleteMapping("/deleteAccount/{accno}")
	public String deleteAccount(@PathVariable int accno) {
		System.out.println("AC-deleteAccount");
		accountService.deleteAccount(accno);
		String msg = "Account deleted successfully";
		return msg;
	}
	
	@GetMapping("/myAccounts")
	public List<Account>getAllAccounts(){
		System.out.println("AC-getAllAccounts");
		List<Account> accList = accountService.getAllAccounts();
		return accList;
	}
	
	@GetMapping("/myAccounts/city/{city}")
	public List<Account> getAccountsByCity(@PathVariable String city){
		System.out.println("AC-getAllAccounts");
		List<Account>accList = accountService.getAccountsBycity(city);
		return accList;
	}
	
	@GetMapping("/myAccounts/bcode/{bcode}")
	public List<Account> getAccountsByCode(@PathVariable String bcode){
		System.out.println("AC-getAllAccounts");
		List<Account>accList = accountService.getAccountsByBcode(bcode);
		return accList;
	}
}


/*
@GetMapping("/account/{accno}")
public Account getAccountByAccNo(@PathVariable("accno") int accountNumber) {
    return accountService.getAccountByAccno(accountNumber);
}

If your method parameter name is different from the URL path variable name:
you must specify "accno" because method parameter accountNumber doesn’t match accno

*/
