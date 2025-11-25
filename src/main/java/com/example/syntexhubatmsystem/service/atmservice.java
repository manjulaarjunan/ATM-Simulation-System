package com.example.syntexhubatmsystem.service;
import org.springframework.stereotype.Service;
@Service
public class atmservice {
	private final String pin="1234";
	private double balance=10000;
	public double getBalance() {
		return balance;
	}
	public  String pinverification(String pinnumber)
	{if(pinnumber.equals(pin))
		{return "pin number verified";
		}
		else
		{return "Incorrect pin number";
		}
	}
	public String  checkbalance(String pinnumber)
	{if(pinnumber.equals(pin))
		{return  "Balance="+getBalance();
		}
		else
		{return "Incorrect pin number";
		}}
	public String  deposit(String pinnumber,double amount)
	{
	if(pinnumber.equals(pin))
		{
		if(amount<=0)
			{
			return "your deposit amount must be greater than 0";
			}
			return  "Balance="+(balance+=amount);
		}
		else
		{
		return "Incorrect pin number";
		}
		}
	public String withdraw(String pinnumber,double amount)
	{
		if(pinnumber.equals(pin))
		{
			if(amount>balance)
			{
				return "Insuffient balance";
			}
			else if(amount<=0)
			{
				return "Invalid amount";
			}
			return "your with draw is successful and your balance is ="+(balance-=amount);
		}
		else
		{
			return "Incorrect pin number";
		}
	}
	
		

	

}
