class semester{
	String sub1;
	String sub2;
	String sub3;
	String sub4;
	String sub5;
	int marks;

	



public semester(String sub1, String sub2, String sub3, String sub4, String sub5, int marks) {
		super();
		this.sub1 = sub1;
		this.sub2 = sub2;
		this.sub3 = sub3;
		this.sub4 = sub4;
		this.sub5 = sub5;
		this.marks = marks;
	}





@Override
public String toString() {
	return "semester [sub1=" + sub1 + ", sub2=" + sub2 + ", sub3=" + sub3 + ", sub4=" + sub4 + ", sub5=" + sub5
			+ ", marks=" + marks + "]";
}



public void Result() {
	if(marks>=250) {
		System.out.println(marks);
		System.out.println("pass");
	}
		else {
			System.out.println("fail");
		}
	}
}


public class Exam{
	
	public static void main(String[] args) {
	
semester sem1=new semester("M1","SE","OS","DE","AI",230);
System.out.println(sem1);
sem1.Result();

semester sem2=new semester("M2","BEE","IRS","DAA","CC",280);
System.out.println(sem2);
sem2.Result();

	}

}





