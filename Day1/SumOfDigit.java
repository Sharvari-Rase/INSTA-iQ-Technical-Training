
//reverse of 5 digit no.
//reverse the number (Basic of programinig)
//H.W= find sum of 1st and last digit in 9 digit number in(3step) n1=no%10 n2= 
//sum of 5 digit
class SumOfDigit{
	public static void main(String args[]){
	int no=45;
	int n1=no%10;
		no=no/10;
	int n2=no%10;
		no=no/10;

	int n3=no%10;
		no=no/10;

	int n4=no%10; 
		no=no/10;

	int n5=no%10;
		no=no/10;

	int res=n1*10000+n2*1000+n3*100+n4*10+n5;
	System.out.print("res="+res);
	}
}
