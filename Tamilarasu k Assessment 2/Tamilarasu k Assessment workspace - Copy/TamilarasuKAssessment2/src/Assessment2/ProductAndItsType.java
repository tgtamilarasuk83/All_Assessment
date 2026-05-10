package Assessment2;

/*
 * Author : Tamilarasu k
 * Department : CSE
 * Date : 6-3-16
 * program :2 ) products and its type
 */
abstract class Product{
	
	
	

	int productId;
	String productName;
	double price;
	
	Product(int productId, String productName, double price){
		this.productId = productId;
		this.price = price;
		this.productName = productName;
	}
	
	public void display() {
        System.out.println("\n===== Product Details =====");
        System.out.println("Product ID   : " + productId);
        System.out.println("Product Name : " + productName);
        System.out.println("Price        : ₹" + price);
        System.out.println("===========================\n");
    }
	
	
	class ElectronicProduct extends Product{
		int warrenty;
		
		
		ElectronicProduct(int productId, String productName, double price, int warrenty){
			super(productId,productName,price);
			this.warrenty = warrenty;
			
			
		}
		
		
	}

	
public class ProductAndItsType {
	public static void main(String args[]) {
		
	}
}

}
