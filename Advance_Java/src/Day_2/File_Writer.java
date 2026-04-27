package Day_2;
import java.io.*;

public class File_Writer {
	public static void main(String[] args) throws IOException {
		FileWriter file_writer = new FileWriter("Demo.txt");
		file_writer.write("My name is Trishita Maity");
		file_writer.write("\n");
		char[] c = {'a', 'b', 'c'};
		file_writer.write(c);
		file_writer.flush();
		file_writer.close();
		FileReader file_reader = new FileReader("Demo.txt");
		int read = file_reader.read();
		while(read != -1) {
			System.out.println(read);
			read = file_reader.read();
		}
	}
}