import java.util.Random;
class ram050
{
	public static void main(String args[])
	{
		Random sr = new Random();
		int otp8 = sr.nextInt(89999999)+10000000;
		System.out.println("OTP: " +otp8 );
	}
}