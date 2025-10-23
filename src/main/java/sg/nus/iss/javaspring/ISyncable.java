package sg.nus.iss.javaspring;

public interface ISyncable {
    public String getCode();
    public String encode();
    public void decode(String s);
}
