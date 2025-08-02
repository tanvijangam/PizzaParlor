package pratice;

import java.util.Scanner;

class Order
{
	int orderId;
	String orderName;
	
	Scanner sc=new Scanner(System.in);
	public void acceptOrder()
	{
		System.out.println("\nEnter Order Id:");
		orderId =sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the order name");
		orderName=sc.nextLine();
	}//end of method
	public void displayOrder()
	{
		System.out.println("\t"+ orderId+"\t\t"+orderName);
	}
}
class Queue
{
	final int MAX=5;
	Order[]queue=new Order[MAX];
	int front,rear;
	 public Queue()
	 {
		 front = rear=-1;
	 }
	 boolean isFull()
     {
	return (front==0&& rear == MAX-1)||(front == rear+1);	 
     }
	 boolean isEmpty()
	 {
		 return front==-1;
	 }
	 public void enqueue()
	 {
		 if (isFull())
		 {
			System.out.println("can't place order ! Queue is full!") ;
		 }
		 else 
		 {
			 Order temp = new Order();
			 temp.acceptOrder();
			 if (rear==MAX-1 && front !=0)
			 {
				 rear=-1;
			 }//end if
			 rear++;
			 queue[rear]=temp;
			 System.out.println("Order Place Successfully!") ;
			 
			 if(front==-1)
				 front=0;
		 }//end else
	 }
	 public void dequeue()
	 {
		 if (isEmpty())
	 {
		 System.out.println("\nNo order to Serve!") ;
	 }//end if
		 else
		 {
			 System.out.println("Order Served Successfully!!") ;
			 queue[front].displayOrder();
			 
			 if (front==rear)
			 {
				 front=rear=-1;
			 }//end if
			 else
			 {
				 front++;
				 if(front==MAX)
					 front=0;
			 }//end else
		 }//end of outer else
	 }
	 public void display ()
	 {
		 if(isEmpty())
		 {
			 System.out.println("\nNo order to display!") ;
		 }//end if
		 else
		 {
			 System.out.println("\n\t_______________Order in Queue!") ;
			 System.out.println("\n\tOrder ID\tOrderer Name!") ;
			 System.out.println("\t_______________________________") ;
			 
			 int i = front;
			 if (front<=rear) 
			 {
				 while(i<=rear)
				 {
					 queue[i].displayOrder();
				 }//end while
			 }
			 else
			 {
				 while(i<MAX)
				 {
					 queue[i].displayOrder();
					 i++;
				 }//end while
			 }//end else
		 }//end of outer else
	 }//end of function
}

public class PizzaParlor 
{
public static void main (String args[])
{
	Scanner sc = new Scanner(System.in);
	Queue q= new Queue();
	int ch;
	
	do {
		System.out.println("\n___________________Pizza Parlor Menu______________");
		System.out.println("1.Place Order");
		System.out.println("2. Serve Order");
		System.out.println("3.Display Order");
		System.out.println("4.Exit");
		System.out.println("___________________") ;
		System.out.println("Enter your choice") ;
		ch = sc.nextInt();
		System.out.println("______________") ;
		
		switch (ch)
		{
		case 1:
		    q.enqueue();
		    break;
		case 2:
			q.dequeue();
			break;
		case 3:
			q.display();
			break;
		case 4:
			System.out.println("Exiting program..."); 
			break;
			default:
				System.out.println("Invaild choice!") ;
		}//end switch
	}while(ch!=4);
  }//end main
}//end of pizza parlor
