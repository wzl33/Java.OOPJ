package sg.nus.iss.javaspring;

public class PositiveNumber {
    private int positiveNumber;
    public PositiveNumber() {}
    public PositiveNumber(int positiveNumber) {
        this.positiveNumber = positiveNumber;
    }
    public int getN() {
        return positiveNumber;
    }
    public boolean setN(int positiveNumber) {
        if (positiveNumber <= 0) {
            return false;
        }
        else {
            this.positiveNumber = positiveNumber;
            return true;
        }
    }
}
