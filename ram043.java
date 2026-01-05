class ram043
{
	public static void main(String args[])
	{
		int n,n1,n2,n3,n4,n5,n6,sum;
		n = 123456;

		n6 = n % 10;
		n = n / 10;

		n5 = n % 10;
		n = n / 10;

		n4 = n % 10;
		n = n / 10;

		n3 = n % 10;
		n = n / 10;
		
		n2 = n % 10;
		n = n / 10;

		n1 = n % 10;
		sum = n1+n2+n3+n4+n5+n6;

		System.out.println("Sum of Six Digit Numbers " +sum );
	}
}