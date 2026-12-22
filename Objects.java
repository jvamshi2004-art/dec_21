class  Addstudent {

int rollno;
String name;
String branch;




@Override
public String toString() {
	return "Addstudent [rollno=" + rollno + ", name=" + name + ", branch=" + branch + "]";
}

}


public class Objects {

	public static void main(String[] args) {
		
Addstudent s1=new Addstudent();
s1.name="pavan";
s1.rollno=5;
s1.branch="cse";
System.out.println(s1);
	
	Addstudent s2=new Addstudent();
	s2.name="madhavan";
	s2.rollno=6;
	s2.branch="cse";
	System.out.println(s2);
	Addstudent s3=new Addstudent();
	s3.name="dinesh";
	s3.rollno=7;
	s3.branch="cse";
	System.out.println(s3);
	Addstudent s4=new Addstudent();
	s4.name="sai";
	s4.rollno=0;
	s4.branch="cse";
	System.out.println(s4);
	Addstudent s5=new Addstudent();
	s5.name="shiva";
	s5.rollno=4;
	s5.branch="cse";
	System.out.println(s5);
}
}