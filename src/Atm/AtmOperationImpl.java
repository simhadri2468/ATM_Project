package Atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AtmOperationImpl implements Atminteface
{
  Atm atm=new Atm();
  Map<Double,String>ministmt=new HashMap<>();
	@Override
	public void viewBalance() 
	{
		System.out.println("AvaliableBalance:"+atm.getBalance());
		
	}

	@Override
	public void withdrawAmount(double withdrawAmount) 
	{
		if(withdrawAmount%500==0)
		{
			if(withdrawAmount<=atm.getBalance())
			{
				System.out.println("Collect The Cash.."+withdrawAmount);
				atm.setBalance(atm.getBalance()-withdrawAmount);
				ministmt.put(withdrawAmount, "Amount Withdraw");
				viewBalance();
			}
			else
			{
				System.out.println("Insufficent Balance..");
			}
			
		}
		else
		{
			System.out.println("Enter the  amount in terms of 500");
		}
		
		
	}

	@Override
	public void depositeAmount(double depositeAmount)
	{
		System.out.println("depositedAmount is:"+depositeAmount);
		atm.setBalance(atm.getBalance()+depositeAmount);
		ministmt.put(depositeAmount, "Deposited Sucessfully");
		viewBalance();
	}

	@Override
	public void viewMiniStatement()
	{
		Set<Double>set=ministmt.keySet();
		for(Double d:set)
		{
			System.out.println(d+"-"+ministmt.get(d));
		}
		
	}
	

}
