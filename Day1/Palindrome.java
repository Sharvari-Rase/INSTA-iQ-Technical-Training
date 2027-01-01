//Reverse the given number //41
public class Palindrome{
	public static void main(String args[]){
	int no=121;
	int orignal=no;
	int rem,rev=0;
	while(no>0){
	rem=no%10;
	rev=rev*10+rem;
	no=no/10;
	}

	if(orignal==rev){
		System.out.print("No is Palindrome");
	}else{
		System.out.print("No is not Palindrome");

	}
 }
}