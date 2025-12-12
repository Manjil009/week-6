
public class twoD{
 public static void main(String[] args) {

        
        int m1[][] = new int[2][3];   

        
        int m2[][] = new int[1][2];

        
        int m3[][] ={{1, 2, 3},{4, 5, 6}};

    
        System.out.println("Rows in matrix1: " + m1.length);
        System.out.println("Columns in matrix1: " + m1[1].length);

        System.out.println("Matrix3 values:");
        for (int i = 0; i < m3.length; i++) {
            for (int j = 0; j < m3[i].length; j++) {
                System.out.print(m3[i][j] + " ");
            }
            System.out.println();
        }
    }
}
