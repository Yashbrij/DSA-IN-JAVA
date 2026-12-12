import java.util.*;


public class arrayCC {
     public static int linearSearch(int numbers[],int key){
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i]==key) {
                    return i;
                }
                
            }
            return -1;
        }
        public static void main(String[] args) {
        
            int numbers[]={2,4,5,6,7,8,9,10,13,14,152,6};
            int key = 10;
        
            int index = linearsearch(numbers,key);
            if (index==-1) {
                System.out.println("not found");
            } else {
                System.out.println("key ");
            }
        
    }
}
