import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        // Define Data Types
        Scanner inputVal = new Scanner(System.in);
        int personAge;
        double personWeight;
        double personHeartRate;
        double personTime;
        double personCaloriesWomen;
        double personCaloriesMen;

        //Get input values or variable for person
        System.out.println("Please enter a person age:");
        personAge = inputVal.nextInt();

        System.out.println("Please enter a person weight:");
        personWeight = inputVal.nextDouble();

        System.out.println("Please enter a person heart rate:");
        personHeartRate = inputVal.nextDouble();

        System.out.println("Please enter a person time:");
        personTime = inputVal.nextDouble();

        // Calculate calories for Women
        personCaloriesWomen = ((personAge * 0.074) - (personWeight * 0.05741) + (personHeartRate * 0.4472) - 20.4022) * personTime / 4.184;

        // Calculate calories for Men
        personCaloriesMen = ((personAge * 0.2017) + (personWeight * 0.09036) + (personHeartRate * 0.6309) - 55.0969) * personTime / 4.184;

        System.out.printf("%d %.2f %.2f %.2f\n", personAge, personWeight, personHeartRate, personTime);
        System.out.printf("Women: %.2f\n", personCaloriesWomen);
        System.out.printf("Men: %.2f", personCaloriesMen);

        }
    }