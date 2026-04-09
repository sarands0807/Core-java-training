import java.util.*;
public class LinkedListCRUDDemo {
	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<String>();
		Scanner s= new Scanner(System.in);
		int choice;
		
		do
		{
			System.out.println("CRUD Demo");
			System.out.println("1. ADD Element");
			System.out.println("2. View Element");
			System.out.println("3. Update Element");
			System.out.println("4. Delete Element");
			System.out.println("5. Exit");
			System.out.println("Enter your Choice: ");
			choice = s.nextInt();
			
		switch(choice)
		{
		case 1:
			System.out.println("Enter element to add: ");
			String element =s.next();
			list.add(element);
			System.out.println("Element Added successfully");
			break;
			
		case 2:
			System.out.println("List elements are as follows: ");
			for(int i=0;i<list.size();i++)
			{
				System.out.println(i+" "+list.get(i));
			}
			break;
			
		case 3:
			System.out.println("Enter index to update: ");
			int index = s.nextInt();
				if(index>=0 && index<list.size())
				{
					System.out.println("Enter new value: ");
					String newValue = s.next();
					list.set(index, newValue);
					System.out.println("Enter Updated...");
					
				}
				else
				{
					System.out.println("Invalid Index!!!");
					
				}
				break;
				
		case 4:
			System.out.println("Enter index to delete:");
			int index1 = s.nextInt();
			if(index1>=0 && index1<list.size())
			{
				list.remove(index1);
				System.out.println("Element Deleted...");
				
			}
			else
			{
				System.out.println("Invalid Index!!!");
			}
			break;
			
		case 5:
			System.out.println("Existing...");
			System.exit(0);
			break;
			
		default:
			System.out.println("You jave entered wrong choice!!!");
		}
		}while(choice!=5);
		s.close();
	}

}
