package Day_1;
import java.util.Random;
import java.util.function.*;

public class Main {
	public static void main(String[] args) {
		Demo demo = new Demo_Implementation();
		Demo demo_1 = ()->{
			System.out.println("Give the implementation by using anonymous class");
		};
		Demo.test();
		demo.sample();
		demo_1.sample();
		Demo_2 demo_2 = (number)->{
			System.out.println("Number: " + number);
		};
		demo_2.print(100);
		Predicate<Integer> iseven = number -> number % 2 == 0;
		System.out.println(iseven.test(25));
		Function<Integer, Integer> multiplication = number -> number * number;
		System.out.println(multiplication.apply(2));
		Supplier<Integer> random = () -> new Random().nextInt(1000);
		System.out.println(random.get());
		Consumer<Integer> con = num -> num = num - 1;
		con.accept(45);
	}
}
class Demo_Implementation implements Demo {
	@Override
	public void sample() {
		System.out.println("Give the implementation by using Demo_Implementation");
	}
}