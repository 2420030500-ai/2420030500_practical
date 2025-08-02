import java.util.*;
public class number {
          public static void main(String args[]){

          Scanner  sc = new Scanner (System.in);
          System.out.println("enter the name");
                String  name = sc.nextLine();
                System.out.println(name.split("\\s+").length);
         }
}
