package com.userdefinedException;

import java.util.Scanner;

public class Exception

	{ 
	 private String name; 
	 private int jn; 
	 private int speed; 
	 private static boolean[] jNumbers = new boolean[100]; 
	 Scanner sc = new Scanner(System.in); 
	  
	 private boolean validateName(String name) 
	 { 
	  //if(checkOnlyAlphabets(name)&&checkUpperCase(name)) 
	  if(!Character.isUpperCase(name.charAt(0))) 
	  { 
	   try 
	   { 
	    throw new NotUpperCaseException(); 
	   } 
	   catch(NotUpperCaseException e) 
	   { 
	    System.out.println("First Character Not in UpperCase"); 
	    System.out.println("Re-Enter the valid name....."); 
	    name = sc.next(); 
	    return validateName(name); 
	   } 
	  } 
	  return true; 
	 } 
	 private void checkOnlyAlphabets(String name) 
	 { 
	  int countAlphabets=0; 
	  for(int i=0;i<=name.length()-1;i++) 
	  { 
	   char ch=name.charAt(i); 
	   if(Character.isAlphabetic(ch)) 
	   { 
	    countAlphabets++; 
	   } 
	  } 
	  if(countAlphabets!=name.length()) 
	  { 
	   try 
	   { 
	    throw new NotOnlyAlphabetsException(); 
	   } 
	   catch(NotOnlyAlphabetsException e) 
	   { 
	    System.out.println("Name contains non-alphabetic characters"); 
	    System.out.println("Re-Enter the valid name....."); 
	    name = sc.next(); 
	    checkOnlyAlphabets(name); 
	   } 
	  } 
	   
	 } 
	 private boolean checkUpperCase(String name) 
	 { 
	  char ch=name.charAt(0); 
	  if(ch>='A'&&ch<='Z') 
	  { 
	   return true; 
	  } 
	  else 
	  { 
	   return false; 
	  } 
	 } 
	 private boolean validateJerseyNumber(int jn) 
	 { 
	  if(jn<10||jn>99) 
	  { 
	    try  
	    { 
	     throw new InvalidJerseyNumberException(); 
	    } 
	    catch(InvalidJerseyNumberException e) 
	    { 
	     System.out.println("Jersey Number must be exactly 2 digits"); 
	     System.out.println("Re-Enter the valid Jersey Number..."); 
	     jn = sc.nextInt(); 
	     return validateJerseyNumber(jn); 
	    } 
	  } 
	  if (jNumbers[jn]) 
	  { 
	        try 
	        { 
	             throw new DuplicateJerseyNumber(); 
	        } 
	        catch (DuplicateJerseyNumber e) 
	        { 
	              System.out.println("Jersey number " + jn + " is already taken. Please choose another."); 
	              System.out.println("Re-Enter the valid Jersey Number..."); 
	              jn = sc.nextInt(); 
	              return validateJerseyNumber(jn);   
	        } 
	   } 
	  jNumbers[jn] = true; 
	     return true; 
	 } 
	  
	 private boolean checkDigit(int jn) 
	 { 
	  int countOfDigits=0; 
	  while(jn>0) 
	  { 
	   countOfDigits++; 
	   jn/=10; 
	  } 
	  if(countOfDigits!=2) 
	  { 
	   try 
	   { 
	    throw new InvalidDigitException(); 
	   } 
	   catch(InvalidDigitException e) 
	   { 
	    System.out.println("The number must be exactly 2 digits."); 
	    System.out.println("Re-Enter a valid 2-digit number:"); 
	    jn = sc.nextInt(); 
	    return checkDigit(jn); 
	   } 
	  } 
	  return true; 
	 } 
	 private boolean checkDuplicate(int jn) 
	 { 
	  int []rjn=new int[90]; 
	  String status="NOT PRESENT"; 
	  for(int i=0;i<=rjn.length-1;i++) 
	  { 
	   if(jn==rjn[i]) 
	   { 
	    status="PRESENT"; 
	    try 
	    { 
	     throw new DuplicateJerseyNumber(); 
	    } 
	    catch(DuplicateJerseyNumber e) 
	    { 
	     System.out.println("Jersey number " + jn + " is valid and not a 
	duplicate."); 
	     System.out.println("Please enter a new, unique jersey number."); 
	     jn = sc.nextInt();   
	              return checkDuplicate(jn);  
	    } 
	   } 
	  } 
	  return true; 
	 } 
	 private boolean validateSpeed(int speed) 
	 { 
	  if(speed>=4 && speed<=15) 
	  { 
	   return true; 
	  } 
	  else 
	  { 
	   try 
	   { 
	    throw new InvalidSpeedException(); 
	   } 
	   catch(InvalidSpeedException e) 
	   { 
	    System.out.println("Speed must be between 4 and 15....."); 
	    System.out.println("Re-Enter the valid speed:"); 
	             speed = sc.nextInt();  
	             return validateSpeed(speed);  
	   } 
	  }
	 }
	 
	  
	
	 