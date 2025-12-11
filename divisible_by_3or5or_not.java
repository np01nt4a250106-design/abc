
/**
 * Write a description of class scs here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class divisible_by_3or5or_not
{
  public static void main(String[] args)
{
Scanner obj = new Scanner(System.in);
System.out.println("Please enter any number:");
int N = obj.nextInt();
if (N%3 == 0 || N%5 == 0){
    System.out.println(N + "is  divisible by 3 or 5 ");
    
}
else{
    System.out.println(N + "it is not divisible");
}
obj.close();
}
}