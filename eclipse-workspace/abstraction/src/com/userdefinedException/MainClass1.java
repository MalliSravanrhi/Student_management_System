package com.userdefinedException;

import java.util.Scanner;
public class MainClass1 {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the mobile number");
	long mobile = sc.nextLong();
   if(mobile>=6000000001 && mobile<=9999999999)
   {
	   System.out.println("valid mobile number");
	   System.out.println(mobile);
	   break;
	}
   else
   {
	  while(true)
	  {
		  try
		   {
			   throw new ValidMobileNumberException();
		   }
		   catch(ValidMobileNumberException e) 
		   {
			   System.out.println(e);
			   System.out.println("re-enter the valid input");
			   moblie = sc.nextLong();
			   
		   }
	  }
       }
}
}
	


