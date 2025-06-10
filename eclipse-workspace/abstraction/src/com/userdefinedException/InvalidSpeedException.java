package com.userdefinedException;

public class InvalidSpeedException extends Exception
{
    public String getMessage()
    {
    	return "Invalid Speed in range betwwen 10 to 99";
    }
}
