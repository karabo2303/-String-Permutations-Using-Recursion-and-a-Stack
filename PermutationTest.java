import java.util.*;

/**
 * PermutationTest
 * ---------------
 * Test program that:
 * - Prompts the user for input
 * - Calls StringPermutation to generate permutations
 * - Displays original string, all permutations, and recursive stack trace
 */
public class PermutationTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take user input
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Create object of StringPermutation
        StringPermutation sp = new StringPermutation();

        // Generate permutations
        List<String> permutations = sp.permute(input);

        // Display original string
        System.out.println("\nOriginal String: " + input);

        // Display all permutations
        System.out.println("\nGenerated Permutations:");
        for (String perm : permutations) {
            System.out.println(perm);
        }

        // Display stack trace log
        System.out.println("\nRecursive Stack Trace (Push/Pop order):");
        for (String log : sp.getTraceLog()) {
            System.out.println(log);
        }

        sc.close();
    }
}