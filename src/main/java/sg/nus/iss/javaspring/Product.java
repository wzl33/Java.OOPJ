package sg.nus.iss.javaspring;

public class Product {
    protected String productName;
    protected double basePrice;
    public Product(String productName, double basePrice) {
        this.productName = productName;
        this.basePrice = basePrice;
    }
    public Product() {}
    public double getFinalPrice() {
    return  basePrice;
    }
    public String toString() {
        return "productName=" + productName + ", basePrice=" + basePrice;
    }
}
