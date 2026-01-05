import java.util.Random;
class ram049
{
	public static void main(String []args)
	{
		Random sr = new Random();
		int otp5 = sr.nextInt(89999)+10000;
		System.out.println("OTP: " +otp5 );
	}
}