class ram040
{
	public static void main(String args[])
	{
		int n,d1,d2,d3,d4,res;
		n = 7239;
		d4 = n % 10;
		n = n / 10;

		d3 = n % 10;
		n = n / 10;

		d2 = n % 10;
		n = n  / 10;

		d1 = n % 10;
		res = d1+d2+d3+d4;
		System.out.println(" 4 Digits Sum is " +res );
	}
}