import java.util.TreeSet;

public class TreeSetDemo {
	public static void main(String[] args) {
		
		TreeSet t =new TreeSet();
		//t.add("Rahul");
		//t.add(10);//ClassCastException
		t.add("A");
		t.add("a");
		t.add("B");
		t.add("B");
		t.add("c");
		//t.add(null);//NullpointerException
		System.out.println(t);
		
	}
}
