import java.util.Random;
class ram047
{
	public static void main(String args[])
	{
		Random sr = new Random();
		int otp = sr.nextInt(899)+100;
		System.out.println("Your OTP: " +otp );
	}
}