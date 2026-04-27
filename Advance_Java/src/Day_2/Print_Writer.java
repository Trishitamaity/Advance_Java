package Day_2;
import java.io.*;
public class Print_Writer {
	public static void main(String[] args) throws IOException {
		FileWriter writer = new FileWriter("Demo.txt", true);
		PrintWriter print_writer = new PrintWriter(writer);
		print_writer.println();
		print_writer.println("My name is Pikachu");
		print_writer.println('M');
		print_writer.println(25);
		print_writer.println(true);
		print_writer.flush();
		print_writer.close();
	}
}