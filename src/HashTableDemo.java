import java.util.*;
public class HashTableDemo {
	public static void main(String[] args) {
		Hashtable<Temp,String> h = new Hashtable<Temp,String>();//1
		h.put(new Temp(5),"A");
		System.out.println(h);
	}
}
