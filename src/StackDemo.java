import java.util.Stack;
public class StackDemo {
	public static void main(String[] args) {
		Stack<String> s= new Stack<String>();//LIFO
		System.out.println(s.empty());//true
		s.push("A");
		s.push("B");
		s.push("C");
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.search("C"));//-1
		System.out.println(s.search("A"));//2
	}

}
