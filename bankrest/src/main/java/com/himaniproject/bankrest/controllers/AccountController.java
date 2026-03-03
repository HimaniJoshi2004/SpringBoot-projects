package com.himaniproject.bankrest.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.himaniproject.bankrest.entities.Account;
import com.himaniproject.bankrest.services.AccountServices;

@RequestMapping("/bank/api")
@RestController
public class AccountController {
@Autowired
    private AccountServices accServices;

   
//http://localhost:8083/bank/api/all called as a Get End point
    @GetMapping("/all")
    
    public List<Account> getAll() {
        return accServices.getAllAccounts();
    }
    
    @CrossOrigin(origins ="*")
    @GetMapping("/search/{accno}")
    //http://localhost:8083/bank/api/search/1032
    
    public Account searchAccount(@PathVariable int accno)
    {
    	return accServices.getOneAccount(accno);
    
    }

  
    
    @PostMapping("/add")
    public Account addAccount(@RequestBody Account acc)
    {
    return accServices.addNewAccount(acc);
    }
    @PutMapping("/deposit")
	public String deposit(int accno,float amount)
	{
		return accServices.depositAmount(accno, amount);
	}
	
	@DeleteMapping("/close")
	public String closeAccount(int accno)
	{
		return accServices.deleteAccount(accno);
	}
	
	@CrossOrigin(origins = "*")
	@PutMapping("/transfer")
	public String transferAmount(int fromacc,int toacc,float amount)
	{
		return accServices.transfer(fromacc, toacc, amount);
	}
}
