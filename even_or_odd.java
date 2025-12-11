
/**
 * Write a description of class evenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class even_or_odd{
 public static void main(String[] args)
{
Scanner obj = new Scanner(System.in);
System.out.println("Please enter any number:");
int N = obj.nextInt();
if (N % 2 == 0){
    System.out.println(N + "is an even number");
    
}
else{
    System.out.println(N +"is an odd number");
}
obj.close();
}
}