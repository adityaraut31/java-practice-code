class ram042
{
	public static void main(String args[])
	{
		int n,n1,n2,n3,sum;
		n = 359;
		
		n3 = n % 10;
		n = n / 10;

		n2 = n % 10;
		n = n / 10;

		n1 = n % 10;
		sum = n1+n2+n3;

		System.out.println("Sum of Three Digits numbers " +sum );
	}
}