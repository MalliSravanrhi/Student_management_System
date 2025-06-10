package string_methods;

public class TrimMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//trim() - remove spaces left side and rigth side of a string
		String s = "    welcome   ";
		System.out.println(s.length());
		System.out.println(s);
		System.out.println(s.trim());
		System.out.println(("before triming length is: "+s.length()));
		System.out.println(("after triming length is: "+s.trim().length()));

	}

}
