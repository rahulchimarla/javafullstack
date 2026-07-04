
import com.oops.PersonInfo;

public class Std1 extends PersonInfo{
	



	int rollNo1;
	String name;
	int age;
	int rollNo;

	public Std1(String name,int age,int rollNo) {
		
		
		
	}
	
	public void displayStudentInfo() {
		System.out.println("rollNo:"+rollNo);
	}
	


public static void main(String[] args) {
	Std1 s=new Std1("Rahul",22,480);
	s.displayDetails();
	s.displayStudentInfo();
}

}
	
