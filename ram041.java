class ram041
{
	public static void main(String args[])
	{
		int n,n1,n2,res;
		n = 12;
		
		n2 = n % 10;
		n = n / 10;

		n1 = n % 10;
		res = n1+n2;

		System.out.println("Sum of Two Digits Number: " +res );
	}
}