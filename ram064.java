class ram064
{
	public static void main(String args[])
	{
		Double n1 = Double.parseDouble(args[0]);
		Double cb = n1 * n1 * n1;
		System.out.println("Cube is " +cb);
	}
}

//>javac ram064.java
//>java ram064 64.89
//Cube is 273233.108169