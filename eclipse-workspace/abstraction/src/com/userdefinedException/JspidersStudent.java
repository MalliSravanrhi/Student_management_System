package com.userdefinedException;

public class JspidersStudent {
	
	private String name;
	private long mobileNumber;
	private String emailId;
	private String batchcode;
	private char mockRating;
	public JspidersStudent(String name, long mobileNumber, String emailId, String batchcode, char mockRating) {
		
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.emailId = emailId;
		this.batchcode = batchcode;
		this.mockRating = mockRating;
	}
	@Override
	public String toString() {
		return this.name+" "+this.mobileNumber+" "+this.emailId+" "+this.batchcode+" "+this.mockRating;
	}
	
	
	
	

}
