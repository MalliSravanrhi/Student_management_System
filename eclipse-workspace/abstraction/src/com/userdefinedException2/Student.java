package com.userdefinedException2;

public class Student {

	
			private String name;
			private long mobilenumber;
			private String email;
			private String batchCode;
			private char mockrating;
			
			public Student(String name, long mobilenumber,String email,String batchCode, char mockrating)
			{
				this.name = name;
				this.mobilenumber = mobilenumber;
				this.email = email;
				this.batchCode = batchCode;
			}
			@Override
			public String toString() 
			{
				return this.name+ " " +this.mobilenumber+ " " +this.email + " "+this.batchCode;
			}


}
