//Sum of digits
//Count number of digit the given number
public class SumOfDigits{
	public static void main(String args[]){
	int no=123;
	int rem,sum=0;
	while(no>0){
	rem=no%10;
	sum=sum+rem;
	no=no/10;
	}
	System.out.println(sum);
	}
}