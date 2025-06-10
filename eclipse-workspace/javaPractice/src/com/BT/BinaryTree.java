package com.BT;

import java.util.Scanner;

public class BinaryTree {
	Node root;
	
	public void add(int key)
	{
		root  = new Node(key);
		populate(root);
		
	}
	
	public void populate(Node n)
	{
		System.out.println("Do you want to insertelement left side of:" +n.key);
		boolean left  = new Scanner(System.in).nextBoolean();
		if(left)
		{
			n.left  = new Node(new Scanner(System.in).nextInt());
			populate(n.left);
		}
		System.out.println("Do you want to insertelement right side of:" +n.key);
		boolean right  = new Scanner(System.in).nextBoolean();
		if(right)
		{
			n.right  = new Node(new Scanner(System.in).nextInt());
			populate(n.right);
		}
		
	}
	
	public void prettyDisplay()
	{
		prettyDisplay(root, 0);
		
	}
	public void prettyDisplay(Node n, int level)
	{
		if(n == null)
			return;
		prettyDisplay(n.right, level + 1);
		if(level != 0)
		{
			for(int i = 0;i < level-1;i++)
			{
				System.out.println("|\t");
			}
			System.out.println("==========>" +n.key);
		}
		else
		  System.out.println(n.key);
		prettyDisplay(n.left, level + 1);
	}

}
