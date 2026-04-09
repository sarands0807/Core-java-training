import java.util.*;
public class Test {
 public static void main(String[] args) {
	/*
	 System.out.println("a".compareTo("A"));//32
	 System.out.println("Z".compareTo("g"));
	 System.out.println("A".compareTo("A"));
	 System.out.println("A".compareTo("null"));
*/

//obj1. compareTo(obj2)
//-ive obj1. compareTo(obj2)
//+ive obj1 and obj2 are equal


TreeSet<Integer> t = new TreeSet<Integer>(new MyComparator());
t.add(10);
t.add(0);
t.add(15);
t.add(10);

System.out.println(t);//[0,10,15]
 }
}

