package com.userdefinedException;

public class NotUpperCaseException extends Exception 
{
	public String getMessage()
	{
		return "Alphabets are not in Uppercase";
	}

}
