class laptop{
	private String MAcAddress;
	String Brand;
	String Ram;
	String Storage;
	int price;
	
	
	
	public laptop(String mAcAddress, String brand, String ram, String storage, int price) {
		super();
		MAcAddress = mAcAddress;
		Brand = brand;
		Ram = ram;
		Storage = storage;
		this.price = price;
	}



	@Override
	public String toString() {
		return "laptop [MAcAddress=" + MAcAddress + ", Brand=" + Brand + ", Ram=" + Ram + ", Storage=" + Storage
				+ ", price=" + price + "]";
	}

public void MACAddress(){
	System.out.println(MAcAddress);
	
}
	
}


public class Laptops {

	public static void main(String[] args) {
	
laptop Hp=new laptop("bs83nb2jl4i","hp","16gb","512gb",65000);
System.out.println(Hp);

Hp.MACAddress();


	}

}
