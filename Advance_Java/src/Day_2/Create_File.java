package Day_2;
import java.io.*;

public class Create_File {
	public static void main(String[] args) throws IOException {
		File file = new File("Employee.txt");
		System.out.println(file.exists());
	    if(file.createNewFile()) {
	    	System.out.println("A new file is created");
	    }else {
	    	System.out.println("File was already there");
	    }
	}
}