package Day_2;
import java.io.*;

public class Directory {
	public static void main(String[] args) {
		File file = new File("C:\\Users\\trish\\OneDrive\\Desktop\\SQL Assignments");
		System.out.println(file.isDirectory());
		System.out.println(file.isFile());
		String[] list_of_files = file.list();
		int count = 0;
		for(String name : list_of_files) {
			System.out.println(name);
			count++;
		}
		System.out.println("Total files : " + count);
	}
}