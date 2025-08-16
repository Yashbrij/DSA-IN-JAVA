import java.util.Scanner;

public class largest{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a>=b && a>=c) {

            System.out.println("a is the largest");
            
        } 
        else if (b>=c){
            System.out.println("b is the largest");
        }
        else{
            System.out.println("c is the largest");
        }  
        
        
        String type = ((a%2)==0) ? "a is even" : "a is odd";
        String type1 = ((b%2)==0) ? "b is even" : "b is odd";
        String type2 = ((c%2)==0) ? "c is even" : "c is odd";
      
        System.out.println(type);
        System.out.println(type1);
        System.out.println(type2);
    }


}