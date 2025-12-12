
public class tutorial
{
    public static void main(String [] args){
        int[] age; //declaring an array
        age=new int[5]; //constructing array
        
        System.out.println(age.length);  //length of array
        age[0]=10;
        age[1]=20;
        age[2]=30;
        age[3]=40;
        age[4]=50;
        
        int firstelement=age[0];
        System.out.println(firstelement);
        
        int[] agr={5,10,15,20,25};
        
        int start=0;
        int end=agr.length-1;
        
        for(int i=start; i<=end; i++)
        {
            System.out.println(agr[i]);
        }
        for(int i=end; i>=start; i--){    //reverse ko lagi
          System.out.println(agr[i]);  
        }
        int[][] matrix={ {1,2,3},{4,5,6},{7,8,9}};
        System.out.println(matrix[0][1]);
        System.out.println(matrix[1][0]);
        System.out.println(matrix[1][1]);
        System.out.println(matrix[1][2]);
        
        for(int i=0;i<=matrix.length-1;i++)
        {
         for(int j=0;j<=matrix.length-1;j++)
         {
             System.out.println(matrix[i][j]);
         }
         System.out.println();
        }
        
    }
}