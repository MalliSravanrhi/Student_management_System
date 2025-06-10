package interface_demo;
interface Sample1
{
	void test1();
}
interface Sample2 extends Sample1
{
	void test2();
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
class MainClass1
{
	public static void main(String[] args)
	{
		Demo1 d = new Demo1();
		d.test1();
		d.test2();
	}
}
