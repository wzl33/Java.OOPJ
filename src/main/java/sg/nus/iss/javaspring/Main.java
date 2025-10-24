package sg.nus.iss.javaspring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
    Product book=new Product("Book",10);
    Product Laptop=new TaxableProduct("Laptop",1000,0.07);
    Product Pen=new DiscountedProduct("Pen",1,0.1);
    System.out.println(book.toString()+" ,"+book.getFinalPrice());
    System.out.println(Laptop.toString()+" ,"+Laptop.getFinalPrice());
    System.out.println(Pen.toString()+" ,"+Pen.getFinalPrice());
        }
    }
