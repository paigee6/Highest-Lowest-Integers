import java.util.Scanner;
  
class Main {
  public static void main(String[] args) {

    //this program will identify the smallest and largest of three integers entered by the user

    //declare variables
    
    int userNum1;
    int userNum2;
    int userNum3;

    int max;
    int min;

    Scanner input = new Scanner (System.in);

    //ask user for numbers and UPDATE MAX AND MIN

    System.out.println("Please type your first integer and press ENTER.");
    userNum1 = input.nextInt();
    max = userNum1;
    min = userNum1;

      System.out.println("Please type your second integer and press ENTER.");
    userNum2 = input.nextInt();

    if (userNum2 < min) 
    {
      min = userNum2;
    }
    
    if (userNum2 > max)
    {
     max = userNum2; 
    }

      System.out.println("Please type your third integer and press ENTER.");
      userNum3 = input.nextInt();

      if (userNum3 > max)
      {
        max = userNum3;
      }

    if (userNum3 < min) 
    {
      min = userNum3;
    }
    
    System.out.println("The highest number you entered is " + max);
    System.out.println("The lowest number you entered is " + min);
    
    
  }
}