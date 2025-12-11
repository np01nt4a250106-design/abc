
/**
 * Write a description of class week6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class week6
{
  public static void main (String[] args) 
  {
      //i want to store age of 5 students 
      int[] age =  {18, 20, 19, 13, 25};
      
      //i want to store module-name 
      String[] module = {"Programming" , "INFO", "Networking", "Cybersecurity"};
      String[] name  = {"Ishan Shrestha" , "Anubhab Shrestha" , "Tumyang Hang Chemjong" , "Ansit Bhattarai" , "Ashish Dhakal"};
      
      System.out.println("Length = " + age.length);
      //for loop
      for(int i = 0; i<=4;i++)
      {
          System.out.println(age[i]);
      }
      for(int j = 0; j<=3;j++)
      {
          System.out.println(module[j]);

      }
      for(int k = 0; k<=4;k++)
      {
         
         
          System.out.println(name[k]);
      }
    }
    }
