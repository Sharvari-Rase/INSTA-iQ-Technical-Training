//only print 1 to 1000 palindrome number
//Reverse the given number //41
public class Palindrome1{
	public static void main(String args[]){
	for(int i=1;i<=1000;i++){
	int no=i;
	int orignal=no;
	int rem,rev=0;
	while(i>0){
	rem=i%10;
	rev=rev*10+rem;
	i=i/10;

	}

	if(no==rev){
		System.out.print("No is palindrome"+i);
	}
	
	}

 }
}