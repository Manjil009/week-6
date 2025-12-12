
public class oneD
{
    public static void main(String [] args){
         int first[];


        first = new int[5];

      
        int second[] = new int[5];

      
        int third[] = {10, 20, 30, 40, 50};

       
        System.out.println("first Array length: " +first.length);
        System.out.println("Second Array length: " +second.length);

        System.out.print("third Array values are: ");
        for (int num : third) {
            System.out.print(num + " ");
        
        } 
}
}