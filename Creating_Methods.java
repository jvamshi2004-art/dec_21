class  Addstudent1 {

int rollno;
String name;
String branch;


@Override
public String toString() {
	return "Addstudent1 [rollno=" + rollno + ", name=" + name + ", branch=" + branch + "]";
}


public Addstudent1(int rollno, String name, String branch) {
	super();
	this.rollno = rollno;
	this.name = name;
	this.branch = branch;
}

}

public class Creating_Methods {

	public static void main(String[] args) {
		
		Addstudent1 S1=new Addstudent1(6,"pavan","cse");

System.out.println(S1);
Addstudent1 S2 =new Addstudent1(6,"sai","cse");

System.out.println(S2);

Addstudent1 S3=new Addstudent1(6,"mad","cse");

System.out.println(S3);

Addstudent1 S4=new Addstudent1(6,"dinesh","cse");

System.out.println(S4);

Addstudent1 S5=new Addstudent1(6,"chary","cse");

System.out.println(S5);

Addstudent1 S6=new Addstudent1(6,"shiva","cse");

System.out.println(S6);


	}
}


