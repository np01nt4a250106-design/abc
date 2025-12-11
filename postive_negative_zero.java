
/**
 * Write a description of class postive_negative_zero here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class postive_negative_zero
{
  public static void main(String[] args)
{
Scanner obj = new Scanner(System.in);
System.out.println("Please enter any number:");
int N = obj.nextInt();
if (N > 0){
    System.out.println(N + "is an positive number");
    
}
else if(N<0) {
    System.out.println(N + "is an negative number");
}
else{
    System.out.println(N + "is a zero number");
}
obj.close();
}
}