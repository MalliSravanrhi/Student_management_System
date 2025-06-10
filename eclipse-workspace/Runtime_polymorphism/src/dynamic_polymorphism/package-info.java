package dynamic_polymorphism;

import java.util.Scanner;

interface Employee
{
	void work();
}
class Developer implements Employee
{
	@Override
	public void work()
	{
	     System.out.println("write code");
	}
}
class TestEngineer implements Employee
{
	@Override
	public void work()
	{
	     System.out.println("write test cases");
	}
}
class Admin implements Employee
{
	@Override
	public void work()
	{
	     System.out.println("configure system");
	}
}
class Hr implements Employee
{
	@Override
	public void work()
	{
	     System.out.println("hire new resource");
	}
}
class MainClass11
{
	public static void main(String[] args)
	{
	    Scanner scan = new Scanner(System.in);
	    do 
	    {
	    	Employee emp = null;
	    	System.out.println("press 1 for Developer to work");
	    	System.out.println("press 2 for test engineer to work");
	    	System.out.println("press 3 for Admin to work");
	    	System.out.println("press 4 for Hr to work");
	    	int choice = scan.nextInt();
	    	switch(choice)
	    	{
	    	case 1 : emp = (Employee)new Developer();
	    	break;
	    	case 2 : emp = (Employee)new TestEngineer();
	    	break;
	    	case 3 : emp = (Employee)new Admin();
	    	break;
	    	case 4 : emp = (Employee)new Hr();
	    	break;
	    	default : System.out.println("Inavalid choice...");
	        }
	    if(emp!=null)
	    {
	    	emp.work();
	    }
	    else
	    {
	    	System.err.println("Employee not found..");
	    }
	    System.out.println("press Y to continue..");
	    System.out.println("press N to stop..");
	    }
	    
        while(scan.next().charAt(0) == 'Y');
	}
}
        
        
        