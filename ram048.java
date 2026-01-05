import java.util.Random;
class ram048
{
	public static void main(String args[])
	{
		Random sr = new Random();
		int otp4 = sr.nextInt(8999)+1000;
		System.out.println("OTP: " +otp4 );
	}
}