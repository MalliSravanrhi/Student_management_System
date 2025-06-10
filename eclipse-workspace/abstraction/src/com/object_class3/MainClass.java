package com.object_class3;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Patient p1 = new Patient(1001,"qwe",90,"dengue");
		Patient p2 = new Patient(1001,"iop",90,"dengue");
		Patient p3 = new Patient(1001,"zxc",90,"tb");
		Patient p4 = new Patient(1001,"bnm",90,"dengue");
	    if(p1.equals(p2) && p3.equals(p2) && p4.equals(p2))
		{
			System.out.println("qwe");
			System.out.println("iop");
			System.out.println("zxc");
			System.out.println("bnm");
		}
	    else
	    {
	    	System.out.println("not matching");
	    }

	}

}
