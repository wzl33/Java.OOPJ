package sg.nus.iss.javaspring;

public class Note implements ISyncable{
    private String Title;
    private String Content;
    public Note(String Title, String Content){
        this.Title = Title;
        this.Content = Content;
    }
    public Note(){}
    @Override
    public String getCode(){
        return "N";
    }
    @Override
    public String encode(){
        String str= String.format("%s|%s",Title,Content);
        System.out.println(" Note encode Successfully");
        return str;
    }
    @Override
    public void decode(String str) {
       String[]parts= str.split("\\|");
        if (parts.length!=2){
            System.out.println(" Note decode Error");
            return;
        }
        else {
        Title=parts[0];
        Content=parts[1];
        System.out.println(" Note decoded Successfully");
        }
    }
}
