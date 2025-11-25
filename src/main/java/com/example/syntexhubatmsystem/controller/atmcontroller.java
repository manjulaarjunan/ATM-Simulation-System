package com.example.syntexhubatmsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.syntexhubatmsystem.service.atmservice;

@RestController
@RequestMapping("/atm")
public class atmcontroller {
	@Autowired
	private atmservice s;
	@PostMapping("/pin/{pinnumber}")
	public  String pinverification(@PathVariable String pinnumber)
	{
		return s.pinverification(pinnumber);

}   @GetMapping("/balance/{pinnumber}")
	public String  checkbalance(@PathVariable String pinnumber)
	{
	return s.checkbalance(pinnumber);
	}
@PostMapping("/deposit/{pinnumber}/{amount}")
public String  deposit(@PathVariable String pinnumber,@PathVariable double amount)
{
	return s.deposit(pinnumber, amount);
}
@PostMapping("/withdraw/{pinnumber}/{amount}")
public String withdraw(@PathVariable String pinnumber,@PathVariable double amount)
{
	return s.withdraw(pinnumber, amount);
}
}




	
	


