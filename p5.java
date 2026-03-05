import java.util.Scanner;

class K{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int mid = (n+1)/2;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=mid;j++){

                if(j==1 || i+j==mid+1 || i-j==mid-1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
    }
}

// Output :  K
		
		*		*
		*	*
		*	
		*	*
		*		*

// 	TC : O(n^2)
	SC : O(1)