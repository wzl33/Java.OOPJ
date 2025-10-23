package sg.nus.iss.javaspring;

public class Adder {
    public long add(int a, int b) {
        return a + b;
    }
    public String add(String a, String b) {
        return a.concat(b);
    }
        public Color add(Color color1, Color color2) {
    if (color1.getColor().equals("red") && color2.getColor().equals("blue") || color1.getColor().equals("blue") && color2.getColor().equals("red")) {
        return new Color("Magenta");
    }
    else if (color1.getColor().equals("red") && color2.getColor().equals("green") || color1.getColor().equals("green") && color2.getColor().equals("red")) {
        return new Color("Yellow");
    }
    else if (color1.getColor().equals("blue")&&color2.getColor().equals("green") || color1.getColor().equals("green") && color2.getColor().equals("blue")) {}
        return new Color("Cyan");
    }
}
