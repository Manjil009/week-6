import java.util.Scanner;

/**
 * Write a description of class studentArray here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class studentArray
{
    public static void main(String [] args){
        String[] name={"saroj","sushant","Ujjwal","Rabina","Sandesh"};
        System.out.println("Students Name");
    for(int i=0;i<name.length;i++){
        System.out.println(name[i]);
    }
    String oldname=name[4];
    name[4]="Sad";
    System.out.println("old name:"+oldname);
    System.out.println("new name:"+name[4]);
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a new name:");
    String newname=sc.next();
    name[0]=newname;
    System.out.println("name at index 0 to be updated to:"+name[0]);
    System.out.println("Updated Student list:");
    for(int i=0;i<name.length;i++){
        System.out.println(name[i]);
    }
}
}