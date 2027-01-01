//Check no is armstrong

//print sum of numbers any number using for loop

//Find Factorial of number

/*//only print 1 to 1000 armstrong number


class armstrong1{
	public static void main(String args[]){

	int no=153;
	int save=no;
	int count=0;
	while(no>0){
		 no=no/10;
	    count++;

	}
	no=save;
	int sum=0;
	while (no>0){
	int rem=no%10;
	sum=sum+(int) Math.pow(rem,count); //by default double 
	no=no/10;
	}

	if(sum==save){
	System.out.print("Armstrong");
	}else{
		System.out.print("Not Armstrong");

	}
}
}
 */
class armstrong{
	public static void main(String args[]){

	int no=153;
	int save=no;
	int count=0;
	while(no>0){
		 no=no/10;
	    count++;

	}
	no=save;
	int sum=0;
	while (no>0){
	int rem=no%10;
	sum=sum+(int) Math.pow(rem,count); //by default double 
	no=no/10;
	}

	if(sum==save){
	System.out.print("Armstrong");
	}else{
		System.out.print("Not Armstrong");

	}
}
}
