package pi;
import java.io.File;
import java.io.IOException;

public class File_Handling_Create{
    public static void main(String[] args) {
        File myFile = new File("D:\\JAVA Task\\Task1\\example1.txt");
        
        try{
            // Fix: createNewFile() may throw IOException, so handle it properly
            if(myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace(); // Optional: print stack trace for debugging
        }
        
    }
}