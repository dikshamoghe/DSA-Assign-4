import java.util.Scanner;
class TopRightSpace{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=n; i>=1;i--){
			for(int j=1; j<=n; j++){
				if(i==n-1 && j==n-1){
					System.out.print(" - ");
				}else{
					System.out.print(" 0 ");
				}
			}
			System.out.println();
		}
	}
}



//  output :-
		0 0 0 0
		0 0 -- 0
		0 0 0 0
		0 0 0 0
				
//   TC : O(n^2)
	SC : O(1)