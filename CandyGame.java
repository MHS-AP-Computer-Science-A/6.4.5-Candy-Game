import java.util.Arrays;

public class CandyGame {
    /**
     * Postcondition: Returns true if all the values in arr
     * are equal and false otherwise
     */
    public static boolean allEqual(int[] arr) {

        
        return true;
    }

    /**
     * Postcondition: Plays one round of the candy game 
     * according to the rules
     */
    public static void doRound(int[] arr) {
        
    }

    public static void main(String[] args) {

        // TEST #1
        int[] candies = { 4, 1, 7, 2, 6 };
        int rounds = 0;

        // Loop until all students have identical candy counts
        System.out.println("Starting array:\n" + Arrays.toString(candies) + "\nRounds:");
        while (!allEqual(candies)) {
            doRound(candies);
            System.out.println(Arrays.toString(candies));
            rounds++;

        }
        // Print total rounds
        System.out.println("Total rounds: " + rounds);


        
        // TEST #2
        int[] candies2 = { 15, 12, 9, 11, 0, 250 };
        rounds = 0;

        // Loop until all students have identical candy counts
        System.out.println("\n\nStarting array:\n" + Arrays.toString(candies2) + "\nRounds:");
        while (!allEqual(candies2)) {
            doRound(candies2);
            System.out.println(Arrays.toString(candies2));
            rounds++;

        }
        // Print total rounds
        System.out.println("Total rounds: " + rounds);
    }
}

