import java.util.Scanner;

public class district
{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        String[] district={"Morang","Kathmandu","Kaski","Sindhuli"};
        for(int i=0;i<district.length;i++){
            System.out.println((i+1)+","+district[i]);
        }
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            System.out.println((i+1)+"."+district[i]);
        }
        
    }
}