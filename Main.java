// PARTNER NAME: JANELLE YAMBAO
// PARTNER NAME: NATHANIEL from TLC
// CS111 SECTION #: 1274
// DATE: 3-27-2025

import java.util.Random;

class Main
{
  public static final String DICE_LABEL_1 = "[1]", DICE_LABEL_2 = "[2]", DICE_LABEL_3 = "[3]", DICE_LABEL_4 = "[4]",
                             DICE_LABEL_5 = "[5]", DICE_LABEL_6 = "[6]";

  public static void main(String[] args)
  {
    int count1 = 0, count2 = 0, count3 = 0, count4 = 0, count5 = 0, count6 = 0;
    int currentRoll;

    for(int i = 1; i <= 100; i++)
    {
      currentRoll = roll();
      System.out.println("Roll " + i + ": " + "[" + currentRoll + "]"); // Example calling the roll() method
      if(currentRoll == 1)
      {
        count1++;
      }
      else if (currentRoll == 2) 
      {
        count2++;
      }
      else if (currentRoll == 3)
      {
        count3++;
      }
      else if (currentRoll == 4)
      {
        count4++;
      }
      else if (currentRoll == 5)
      {
        count5++;
      }
      else
      {
        count6++;
      }

    }
    System.out.println();
    System.out.println("Final Roll Counts:");
    System.out.println(DICE_LABEL_1 + ": " + count1 + " times");
    System.out.println(DICE_LABEL_2 + ": " + count2 + " times");
    System.out.println(DICE_LABEL_3 + ": " + count3 + " times");
    System.out.println(DICE_LABEL_4 + ": " + count4 + " times");
    System.out.println(DICE_LABEL_5 + ": " + count5 + " times");
    System.out.println(DICE_LABEL_6 + ": " + count6 + " times");
  }
  
  // Random is a class we can use to generate random numbers
  // You do not need to change anything in the method below
  // Every time you invoke the roll() method, it will generate a random int
  // between 0-5, and then we add 1, so it will return a number between 1-6, just like dice
  public static int roll()
  {
    Random dice = new Random();
    return dice.nextInt(6) + 1;
  }
}

