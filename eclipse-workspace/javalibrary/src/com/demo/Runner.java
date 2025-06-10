package com.demo;

public class MainClass1 {

	public static void main(String[] args) {
		String name = "Sravanthi";
		int countAlphabets = 0;
		for(int i = 0;i<=name.length()-1;i++)
		{
			char ch = name.charAt(i);
			if(character.isAlphabets(ch))
			{
				countAplhabets++;
			}
			if(countAlphabets==name)
			{
				return true;
			}
			else
			{
				return false;
			}
		}

	}

}
public class MainClass2 {
	public static void main(String[] args) {
		String name = "Sravanthi";
		int countAlphabets = 0;
		for(int i = 0;i<=name.length()-1;i++)
		{
			char ch = name.chatAt(0);
			if(ch>='A' && ch<='Z')
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		
		
	}
	
}
