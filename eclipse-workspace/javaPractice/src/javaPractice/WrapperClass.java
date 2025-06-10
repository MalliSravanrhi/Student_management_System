package javaPractice;

public class WrapperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
		Integer boxing = Integer.valueOf(a);
		int unboxing = boxing.intValue();
		Integer autoboxing = 20;
		int autounboxing = autoboxing;
		System.out.println(boxing);
		System.out.println(unboxing);
		System.out.println(autoboxing);
		System.out.println(autounboxing);

	}

}
