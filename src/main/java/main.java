import java.util.Scanner;

public class main {
    public static void main(String[] args){

        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Viliers"};
        String[] stadiums = {"Kingsmead", "st Georges", "Wanderes"};
        int[][] scores = new int[3][3];

        System.out.println("----------------------------------------------------------------------");
        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("----------------------------------------------------------------------");

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; batsmen.length > i; i++){
            for (int j = 0; stadiums.length > j; j++){

                System.out.print("Enter the number of run scored by: " + batsmen[j] + " at " + stadiums[i] + " :");
                scores[j][i] = scanner.nextInt();
            }

        }

        System.out.println("----------------------------------------------------------------------");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("----------------------------------------------------------------------");

        for (int i = 0; 3 > i; i++){
            for (int j = 0; 3 > j; j++){
                System.out.println(batsmen[i] + " runs scored at " + stadiums[j] + " : " + scores[i][j]);
            }
        }

        System.out.println("----------------------------------------------------------------------");
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("----------------------------------------------------------------------");

        int[] totalAtStadiums = new int[3];

        for (int j = 0; j < stadiums.length; j++) {
            for (int i = 0; i < batsmen.length; i++) {
                totalAtStadiums[j] += scores[i][j];
            }
        }

       for (int i = 0; i< 3; i++){
           System.out.printf("%-20s %-10s\n", stadiums[i], totalAtStadiums[i]);
       }

        int maxIndex = 0;
        for (int i = 1; i < totalAtStadiums.length; i++) {
            if (totalAtStadiums[i] > totalAtStadiums[maxIndex]) {
                maxIndex = i;
            }
        }
        System.out.println("STADIUM WITH THE MOST RUNS: " + stadiums[maxIndex]);


    }
}
