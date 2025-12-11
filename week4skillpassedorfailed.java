
/**
 * Write a description of class week4sillpassedorfailed here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class week4skillpassedorfailed
{
  public static void main(String[] args)
{
Scanner obj = new Scanner(System.in);
System.out.println("Please enter your grade:");
int grade = obj.nextInt();
if (grade < 45){
    System.out.println("You are failed");
    
}
else{
    System.out.println("You are passed");
}
obj.close();
}
}