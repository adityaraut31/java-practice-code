import java.util.Random;
class ram046
{
	public static void main(String args[])
	{
		Random sr = new Random();
		int otp = sr.nextInt(1000);
		System.out.println("Your OTP: " +otp );
	}
}