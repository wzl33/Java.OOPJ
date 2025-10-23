package sg.nus.iss.javaspring;

public class Triangle extends Shape {
    private double base,height;
    public Triangle(double base,double height,String color) {
        super(color);
        this.base=base;
        this.height=height;
        type="Triangle";
    }
    public double area(){
        return base*height/2;
    }

}
