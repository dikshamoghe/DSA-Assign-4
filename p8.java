
import java.util.*;
class Pattern3{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();

		for(int i=1; i<=n ; i++){
			for(int j=1; j<=n; j++){
				System.out.print(" "+j+" ");
			}
			System.out.println();
		}
	}
}

// Output :
		1	2	3	4
		1	2	3	4
		1	2	3	4
		1	2	3	4

//   TC : O(n^2)
	SC : O(1)