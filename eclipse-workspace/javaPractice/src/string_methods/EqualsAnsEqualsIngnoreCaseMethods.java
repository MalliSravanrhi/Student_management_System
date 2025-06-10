package string_methods;

public class EqualsAnsEqualsIngnoreCaseMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//equals() - it will returns boolean value and it is case sensitive
		String s1 = "welcome";
		String s2 = "Welcome";
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals("Welcome"));
		
		//equalsIgnoreCase() - it will also returns the boolean value and it is not a case sensitive
		
		System.out.println(s1.equalsIgnoreCase(s2));
		System.out.println(s1.equalsIgnoreCase("WELCOME"));
				
		
	}

}
