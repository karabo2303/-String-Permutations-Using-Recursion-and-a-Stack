import java.util.*;

/**
 * StringPermutation
 * -----------------
 * This class generates all permutations of a given string using recursion.
 * A stack is used to trace each recursive call (push when entering, pop when leaving).
 */
public class StringPermutation {
    private Stack<String> callStack;   // Stack to trace recursive calls
    private List<String> results;      // List to store all generated permutations
    private List<String> traceLog;     // To keep a readable push/pop log

    // Constructor
    public StringPermutation() {
        callStack = new Stack<>();
        results = new ArrayList<>();
        traceLog = new ArrayList<>();
    }

    /**
     * Public method to start permutation generation.
     * @param input the string to permute
     * @return a list of all possible permutations
     */
    public List<String> permute(String input) {
        callStack.clear();
        results.clear();
        traceLog.clear();
        permuteString("", input);
        return results;
    }

    /**
     * Recursive helper method that builds permutations.
     * Each call is traced with stack push/pop.
     * @param prefix    the string built so far
     * @param remaining the characters left to arrange
     */
    private void permuteString(String prefix, String remaining) {
        // Record the current state and push to stack
        String state = "permuteString(prefix=\"" + prefix + "\", remaining=\"" + remaining + "\")";
        callStack.push(state);
        // Indent by stack size to show the stack growing and shrinking
        String indent = "  ".repeat(callStack.size() - 1);
        traceLog.add(indent + "PUSH -> " + state);

        // Base case: no characters left
        if (remaining.isEmpty()) {
            results.add(prefix);
        } else {
            // Recursive case: choose each character and recurse
            for (int i = 0; i < remaining.length(); i++) {
                char ch = remaining.charAt(i);
                String newPrefix = prefix + ch;
                String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);

                permuteString(newPrefix, newRemaining);
            }
        }

        // Pop from stack after recursive calls are done
        callStack.pop();
        traceLog.add(indent + "POP  <- " + state);
    }

    /**
     * Getter for the readable push/pop log of recursive calls.
     */
    public List<String> getTraceLog() {
        return traceLog;
    }
}