class ram060
{
	public static void main(String args[])
	{
		int n1 = Integer.parseInt(args[0]);
		int sqr = n1 * n1;
		int cb = n1 * n1 * n1;
		System.out.println("Square is " +sqr);
		System.out.println("Cude is " +cb);
	}
}

//>javac ram060.java
//>java ram060 10
//Square is 100
//Cude is 1000