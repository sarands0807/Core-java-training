import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListDemo1 {
public static void main(String[] args) {
	LinkedList<String> l = new LinkedList<String>();
	l.add("Rojar");
	l.add("Stephan");
	l.add("Rahul");
	l.add("Lalith");
	l.add("Girish");
	//System.out.println(l);
	
	ListIterator<String> itr =l.listIterator();
	while(itr.hasPrevious())
	{
		String s= itr.previous();
		if(s.equals("Rahul"))
		{
			itr.remove();
			//itr.add("Syed");
			//itr.set("kaushik");
		}
	}
	System.out.println(l);
}
}
