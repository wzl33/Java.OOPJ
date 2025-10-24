package sg.nus.iss.javaspring;

import java.io.File;
import java.util.Scanner;

public class FileUploader {
    public void uploadFile() {
        try {
            String fileName;
            System.out.println("Enter filename to upload:");
            Scanner scanner=new Scanner(System.in);
            fileName= scanner.nextLine();
            scanner.close();
            if (fileName ==null || fileName.equals("")) {
                throw new NullPointerException();
            }
            if (fileName.contains("?")||fileName.contains("*")) {
                throw new IllegalArgumentException();
            }
        }
        catch (NullPointerException N){
            System.out.println("Filename cannot be empty");
        }
        catch (IllegalArgumentException E) {
            System.out.println("Filename contains invalid characters!");
        }
        finally {
            System.out.println("Closing file stream...");
        }
    }
}
