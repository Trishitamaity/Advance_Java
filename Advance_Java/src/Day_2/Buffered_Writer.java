package Day_2;
import java.io.*;

public class Buffered_Writer {
	public static void main(String[] args) throws IOException {
		FileWriter file_writer = new FileWriter("Demo.txt", true);
		BufferedWriter buffered_writer = new BufferedWriter(file_writer);
		buffered_writer.newLine();
		buffered_writer.write("My name is Titli");
		buffered_writer.newLine();
		char[] ch = {'a', 'b', 'c'};
		buffered_writer.write(ch);
		buffered_writer.flush();
		buffered_writer.close();
		BufferedReader buffered_reader = new BufferedReader(new FileReader("Demo.txt"));
		String read = buffered_reader.readLine();
		while(read != null) {
			System.out.println(read);
			read = buffered_reader.readLine();
		}
	}
}