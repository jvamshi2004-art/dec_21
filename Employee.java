class Emp{
	int empid;
	String empname;
	String emprole;
	int empage;
	int empsalary;
	
	
	public Emp(int empid, String empname, String emprole, int empage, int empsalary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.emprole = emprole;
		this.empage = empage;
		this.empsalary = empsalary;
	}
	
	
	@Override
	public String toString() {
		return "Emp [empid=" + empid + ", empname=" + empname + ", emprole=" + emprole + ", empage=" + empage
				+ ", empsalary=" + empsalary + "]";
	}
	
	
	
}
public class Employee {

	public static void main(String[] args) {

Emp men=new Emp(12342,"sai","data analyst",27,45000);
System.out.println(men);
	}

}
