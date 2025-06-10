package interface_demo1;

interface Sample1
{
	void test1();
}
interface Sample2 extends Sample1
{
	void test2();
}
interface Sample3 extends Sample2
{
	void test3();
}
class Demo1 implements Sample3
{
	public void test1()
	{
		System.out.println("Test1 Method");
	}
	public void test2()
	{
		System.out.println("Test2 Method");
	}
	public void test3()
	{
		System.out.println("Test3 Method");
	}
}
public class MainClass2
{
	public static void main(String[] args)
	{
		Demo1 d = new Demo1();
		d.test1();
		d.test2();
		d.test3();
	}
}