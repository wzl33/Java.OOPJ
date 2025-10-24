package sg.nus.iss.javaspring;

public class TaxableProduct extends Product{
    private double taxRate;

    public TaxableProduct() {}
    public TaxableProduct(String productName,double basePrice,double taxRate) {
        this.productName=productName;
        this.basePrice=basePrice;
        this.taxRate = taxRate;
        }

    @Override
    public double getFinalPrice(){
        return basePrice * (1+taxRate);
    }
}
