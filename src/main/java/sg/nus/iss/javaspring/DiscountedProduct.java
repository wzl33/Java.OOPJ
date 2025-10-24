package sg.nus.iss.javaspring;

public class DiscountedProduct extends Product{
    private double discountRate;
    public DiscountedProduct() {}
    public DiscountedProduct(String productName,double basePrice,double discountRate) {
    this.productName=productName;
    this.basePrice=basePrice;
    this.discountRate=discountRate;
    }

    @Override
    public double getFinalPrice() {
        return basePrice*(1-discountRate);
    }
}
