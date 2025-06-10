package javaPractice;

public class Devi 
{
	public void login()
	{
		System.out.println("Enter the amount");
	}
	public void end()
	{
		System.out.println("Thankyou");
	}
	public static void enter()
	{
		System.out.println("inset the card");
		System.out.println("Enter the pin");
	}
	public static void main(String[]args)
	{
		enter();
		Devi l1= new Devi(); 
		l1.login();
		Devi e1=new Devi();
		e1.end();
	}
	}




