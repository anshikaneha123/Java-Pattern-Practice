public class InvertedFullPyramid {
    public static void main(String[]args){
        //row
        int n=5;
        for(int i=1;i<=n;i++){

            //space
            for(int sp=1;sp<=i-1;sp++){
                System.out.print(" ");
            }

            //star
            for(int j=1;j<=2*(n-i)+1;j++)
            {
                System.out.print("*");
            }
               System.out.println();
        }
       
    }
    
}
