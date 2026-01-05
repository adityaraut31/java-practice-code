import java.util.Scanner;
class ram030
{
	public static void main(String []args)
	{
		Scanner sr = new Scanner(System.in);
		double a,s,d,f;
		System.out.print("Enter Value of A: ");
		a = sr.nextDouble();
		System.out.print("Enter Value of S: ");
		s = sr.nextDouble();
		System.out.print("Enter Value of D: ");
		d = sr.nextDouble();
		System.out.print("Enter Value of F: ");
		f = sr.nextDouble();
		System.out.println("Value of A is " +a );
		System.out.println("Value of S is " +s );
		System.out.println("Value of D is " +d );
		System.out.println("Value of F is " +f );
	}
}