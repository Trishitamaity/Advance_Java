package Day_2;
import java.io.*;

public class IEM {
	public static void main(String[] args) {
		File file_1 = new File("IEM");
		System.out.println(file_1.mkdir());
		File file_2 = new File(file_1, "Demo.txt");
		try {
			file_2.createNewFile();
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}