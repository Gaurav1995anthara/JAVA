package EveningPrograms;

import java.util.Scanner;

public class LL {
	Scanner scan = new Scanner(System.in);
	Node head,temp,x;
	class Node
	{
		int data;
		Node next;
		
		public Node(int data)
		{
			this.data = data;
			this.next = null;
		}
	}
	
	public void inserthead()
	{
		System.out.println("enter the elements");
		
		for(int i=1;i<=5;i++)
		{
			int n = scan.nextInt();
			Node p = new Node(n);
		
			if(head == null)
			{
				head = p;
			}
			else
			{
				p.next = head;
				head = p;
			}
		}
	}
	
	public void insertLast()
	{
		System.out.println("enter the elements");
		
		for(int i=1;i<=5;i++)
		{
			int n = scan.nextInt();
			Node p = new Node(n);
			
			if(head == null)
			{
				head = p;
			}
			else
			{
				temp = head;
				while(temp.next!=null)
				{
					temp = temp.next;
				}
				
				temp.next = p;
				p.next = null;
			}
		}
	}
	
	public void insertMid()
	{
		System.out.println("enter the element to be iserted");
		int ele = scan.nextInt();
		Node p = new Node(ele);
		
		System.out.println("enter the position ");
		int pos = scan.nextInt();
		
		temp = head;
		
		if(pos == 1)
		{
			p.next = head;
			head = p;
			
		}
		else
		{
		for(int i=1;i<pos;i++)
		{
			x = temp;
			temp = temp.next;
		}
		
		x.next = p;
		p.next = temp;
		
		}
	}
	
	public void deletehead()
	{
		if(head == null)
		{
			System.out.println("deletion not possible");
		}
		else if(head.next == null)
		{
			System.out.println("deleted data is " + head.data);
			head = null;
		}
		else
		{
			x = head;
			head = head.next;
			x.next = null;
		}
	}
	
	public void deleteLast()
	{
		if(head == null)
		{
			System.out.println("deletion not possible");
		}
		else if(head.next == null)
		{
			System.out.println("deleted data is " + head.data);
			head = null;
		}
		else
		{
			temp = head;
			while(temp.next.next!=null)
			{
				temp = temp.next;
			}
			
			temp.next = null;
		}
	}
	
	public void deleteMid()
	{
		System.out.println("enter the position");
		
		int pos = scan.nextInt();
		
		if(head == null)
		{
			System.out.println("deletion not possible");
		}
		else 
		{
			if(pos == 1)
			{
				x = head;
				head = head.next;
				x.next = null;
			}
			else
			{
			temp = head;
			for(int i=1;i<pos;i++)
			{
				x = temp;
				temp = temp.next;
			}
			
			x.next = temp.next;
		}
		}
		
	}
	
	public void display()
	{
		if(head == null)
		{
			System.out.println("nothing to display");
		}
		else
		{
			temp = head;
			while(temp!=null)
			{
				System.out.println(temp.data);
				temp = temp.next;
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LL v = new LL();
		//v.inserthead();
		v.insertLast();
		//v.deleteMid();
		v.display();
	}

}
