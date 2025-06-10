package interface_demo3;

interface Sample1
{
	void test1();
}
interface Sample2 extends Sample1
{
	void test2();
}
interface Sample3 extends Sample1
{
	void test3();
}
class Demo1 implements Sample2
{
	public void test1()
	{
		System.out.println("Test1 Method");
	}
	public void test2()
	{
		System.out.println("Test2 Method");
	}
}
class Demo2 implements Sample3
{
	public void test1()
	{
		System.out.println("Test1 Method");
	}
	public void test3()
	{
		System.out.println("Test3 Method");
	}
}
public class MainClass3
{
	public static void main(String[] args)
	{
		Demo1 d1 = new Demo1();
		d1.test1();
		d1.test2();
		Demo2 d2 = new Demo2();
		d2.test1();
		d2.test3();
		
	}
}