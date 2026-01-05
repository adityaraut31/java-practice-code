import java.util.Random;
class ram051
{
	public static void main(String args[])
	{
		Random sr = new Random();
		int otp2 = sr.nextInt(89)+10;
		System.out.println("OTP: " +otp2 );
	}
}