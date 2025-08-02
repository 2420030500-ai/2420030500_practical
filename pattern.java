import java.util.*;
public class pattern {
          public static void main(String[] args){
                    // Scanner read =new Scanner(System.in);
                   
 /*

  *             *
  * *         * *
  * * *     * * *
  * * * * * * * *
  * * * * * * * *
  * * *     * * *
  * *         * *
  *             *

 */
int n=5;
     for (int i=1;i<=n;i++){
      for (int j=1;j<=n-i;j++){   
        System.out.print(" ");
      }
      for (int k=1;k<i;k++){
        System.out.print("*");
      }
       for (int k=1;k<=i;k++){
        System.out.print("*");
      
      }
      System.out.println("");
    }
    
     for (int i=n;i>=1;i--){
      int space =n-i;
      for (int j=1;j<=space;j++){   
        System.out.print(" ");
      }
      for (int k=1;k<=2*i-1;k++){
        System.out.print("*");
      }
      //  for (int k=i;k<n;k++){
      //   System.out.print("*");
      
      //  }
      System.out.println();
     
   
    
     }
  }
}