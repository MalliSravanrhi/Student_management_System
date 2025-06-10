package string_methods;

public class ConcatMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "welcome";
		String s2 = "to java";
		String s3 = "library";
		System.out.println(s1+" "+s2);
		System.out.println(s1.concat(s2));
		System.out.println(s1+" "+s2+" "+s3);
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println(s1.concat(s2+s3));
		
		System.out.println("welcome"+" "+"to java");//without using variables
		System.out.println("welcome"+" "+"to java"+" "+"library");
		System.out.println("welcome".concat("to java"));

	}

}
