
/**
 * Write a description of class dss here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class divisible_by_elseif
{
  public static void main(String[] args)
{
Scanner obj = new Scanner(System.in);
System.out.println("Please enter any number:");
int N = obj.nextInt();
if (N%3 == 0){
    System.out.println(N + "is divisible by 3");
    
}
else if(N%5 ==0) {
    System.out.println(N + "is divisible by 5");
}
else{
    System.out.println(N + "it is not divible");
}
obj.close();
}
}