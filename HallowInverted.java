public class HallowInverted{
    public static void main(String[]args){
        //rows
        int n=5;
       //loop for rows
       for(int i=1;i<=n;i++){
        //loop for spaces
        for(int sp=1;sp<=i-1;sp++){
            System.out.print(" ");
        }
        //loop for positions
        for(int j=1;j<=2*(n-i)+1;j++){
            if(i==1||j==1||j==2*(n-i)+1){
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
       }
    }
}
