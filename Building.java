class Appartment{
	int floors;
	int roomno;
	int bedrooms;
	int halls;
	int price;
	String owner;
	public Appartment(int floors, int roomno, int bedrooms, int halls, int price, String owner) {
		super();
		this.floors = floors;
		this.roomno = roomno;
		this.bedrooms = bedrooms;
		this.halls = halls;
		this.price = price;
		this.owner = owner;
	}
	@Override
	public String toString() {
		return "Appartment [floors=" + floors + ", roomno=" + roomno + ", bedrooms=" + bedrooms + ", halls=" + halls
				+ ", price=" + price + ", owner=" + owner + "]";
	}
	
	
	
}

public class Building {

	public static void main(String[] args) {
		
		Appartment Township=new Appartment(20,32,2,1,35000,"pavan");
		System.out.println(Township);
	}

}
