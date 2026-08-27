import java.util.Scanner;
public class math{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);

		System.out.println("Give me two legs of a triangle and I'll give you the hypotenuse");
		System.out.println("Give me the legs like this: 3,4");
		
		String input = scanner.nextLine();
		String[] values = input.split(",");
		double a = Double.parseDouble(values[0]);
		double b = Double.parseDouble(values[1]);
		System.out.println(Math.sqrt(a*a + b*b));
	}

}
