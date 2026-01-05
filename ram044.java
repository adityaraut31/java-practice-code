class ram044
{
	public static void main(String args[])
	{
		int n,n1,n2,n3,n4,n5;
		n = 1234567899;
		
		n1 = n % 100;
		n = n / 100;

		n2 = n % 100;
		n = n / 100;

		n3 = n % 100;
		n = n / 100;

		n4 = n % 100;
		n = n / 100;

		n5 = n % 100;
		System.out.println(n1+""+n2+""+n3+""+n4+""+n5);
	}
}