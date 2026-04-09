import java.util.*;
public class Employee {
	int empId;
	String empName;
	
	public Employee() {}

	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + "]";
	}
	
	public int compareTo(Object o)
	{
		int id1 = this.empId;
		Employee e = (Employee)o;
		int id2 =e.empId;
		
		if(id1<id2)
			return -1;
		else if(id1<id2)
			return +1;
		else
			return 0;
	}
	
	public static void main(String[] args) {
		Employee e1 = new Employee(121,"Rahul");
		Employee e2 = new Employee(120,"Priyanka");
		Employee e3 = new Employee(119,"Saran");
		Employee e4 = new Employee(118,"Preeti");
		Employee e5 = new Employee(117,"Nithin");
		Employee e6 = new Employee(116,"Saran");
		
		TreeSet<Employee> t = new TreeSet<Employee>(new MyComp());
		t.add(e1);
		t.add(e2);
		t.add(e3);
		t.add(e4);
		t.add(e5);
		t.add(e6);
		
		System.out.println(t);
	}
}
