package sg.nus.iss.javaspring;

public class LED_Lamp {
    private LED lightNow;
    public LED_Lamp() {}
    public boolean showLight(int LightIdx){
        if (lightNow !=null&&lightNow.isLEDOn()){
            lightNow.turnOff();
        }
        else {
            switch (LightIdx) {
                case 0:
                    LED red= new LED("red");
                    red.turnOn();
                    lightNow = red;
                    red.turnOff();
                    System.out.println("Light is now red");
                    return true;
                case 1:
                    LED green= new LED("green");
                    green.turnOn();
                    lightNow = green;
                    green.turnOff();
                    System.out.println("Light is now green");
                    return true;
                case 2:
                    LED blue= new LED("blue");
                    blue.turnOn();
                    lightNow = blue;
                    blue.turnOff();
                    System.out.println("Light is now blue");
                    return true;
                default:
                    System.out.println("Error!! Expects 0, 1 or 2.");
                    return false;

            }
        }
        return false;
    }
}
