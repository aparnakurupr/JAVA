package basics.collections;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
 public static void main(String[] args ) {
	 List<Integer> numbers = new ArrayList<Integer>();
	 numbers.add(1);
	 numbers.add(3);
	 numbers.add(5);
	 numbers.add(11);
	 numbers.add(7);
	 System.out.println(numbers);
	 numbers.sort((number1,number2)-> (number2 - number1));
	 System.out.println(numbers);
 }
}
