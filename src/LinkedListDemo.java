import java.util.*;

public class LinkedListDemo {
 public static void main(String[] args) {
	LinkedList l = new LinkedList();
	System.out.println(l instanceof RandomAccess);
	System.out.println(l instanceof Cloneable);
	
	
	l.add("Rahul");
	l.add(30);
	l.add("Nikitha");
	l.add(30);
	System.out.println(l);
for (Object i : l)
{
	System.out.println(i);
}

//l.addLast();
//l.addFirst();
//l.addAll(0, l);
}
}
