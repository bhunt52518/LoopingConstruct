import java.util.ArrayList;
import java.util.Scanner;


public class LoopingConstruct {
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        float[] numberArray = new float[5];
        float total = 0.0f;
        float average;
        float maximum;
        float minimum;
        float interestTotal;

        int i = 0;
        while ( i < 5) {
            System.out.print("Enter a number: ");
            float userInput = scnr.nextFloat();

            numberArray[i] = (userInput);
            i++;
        }

        maximum = numberArray[0];
        minimum = numberArray[0];

        for (i = 0; i < numberArray.length; i++) {
            total += numberArray[i];

            if (numberArray[i] > maximum) {
                maximum = numberArray[i];
            }
            if (numberArray[i] < minimum) {
                minimum = numberArray[i];
            }
        }

        average = total/numberArray.length;
        interestTotal = total * 0.2f;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + maximum);
        System.out.println("Minimum: " + minimum);
        System.out.println("Total Interest: " + interestTotal);

        scnr.close();
    }
}
