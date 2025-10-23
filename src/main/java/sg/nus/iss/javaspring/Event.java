package sg.nus.iss.javaspring;

public class Event implements ISyncable{
private String  Name;
private String  Location;
private String  Day;
private String  Month;
private String  Year;
private String  Hour;
private String  Minute;
public Event(){}
    public Event(String Name,String Location,String Day,String Month,String Year,String Hour,String Minute){
        this.Name=Name;
        this.Location=Location;
        this.Day=Day;
        this.Month=Month;
        this.Year=Year;
        this.Hour=Hour;
        this.Minute=Minute;
    }
    public String getCode() {
        return "E";
    }
    @Override
    public String encode() {
    String str =  String.format("%s|%s|%s|%s|%s|%s|%s", Name, Location, Day, Month, Year, Hour, Minute);
    System.out.println("Event encoded successfully.");
    return str;
    }
    @Override
    public void decode(String str) {
    String[] parts = str.split("\\|");
        if (parts.length != 7) {
            System.out.println("Incorrect Contact format. Decode unsuccessful.");
            return;
        }
        Name = parts[0];
        Location = parts[1];
        Day = parts[2];
        Month = parts[3];
        Year = parts[4];
        Hour = parts[5];
        Minute = parts[6];
        System.out.println("Contact decoded successfully.");
    }
}