import java.util.Random;
class ram052
{
	public static void main(String args[])
	{
		Random sr = new Random();
		int otp1 = sr.nextInt(9);
		System.out.println("OTP: " +otp1 );
	}
}