import java.util.*;
public class HashSetDemo {
public static void main(String[] args) {
	//HashSet<String> h = new HashSet<String>();//16
	LinkedHashSet<String> h = new LinkedHashSet<String>();
	h.add("Z");
	h.add("A");
	h.add("B");
	h.add("C");
	h.add("D");
	System.out.println(h);
	System.out.println(h.add("D"));
	System.out.println(h);
}
}
