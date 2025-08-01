package classandbject;

class Product {
	String name;
	int productId;
	double price;
	

	Product(int productId,String name,double price)
	{
		this.productId=productId;
		this.name=name;
		this.price=price;
	}
	void displayDetails()
	{
		System.out.println("Product ID :"+productId);
		System.out.println("Name :"+name);
		System.out.println("Price : "+price);
	}
}
class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		Product p=new Product(101,"Hemaa",15000.0);
		p.displayDetails();
		
		
		
	}

}
