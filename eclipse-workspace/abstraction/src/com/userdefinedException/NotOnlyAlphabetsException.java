package com.userdefinedException;

public class NotOnlyAlphabetsException extends Exception {
	
	public String getMessage()
	{
		return "only alphabetic characters";
	}

}
