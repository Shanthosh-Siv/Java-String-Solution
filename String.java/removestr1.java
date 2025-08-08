import java.util.*;
public class removestr1 {
    public static void removeStepByStep(String str1, String str2) {
        int step = 1;
        String lastIterationResult = str1;

        while (str1.contains(str2)) {
            lastIterationResult = str1.replaceFirst(str2, "");
            str1 = lastIterationResult;
            step++;
        }

        // Print the result of the last iteration
        if (lastIterationResult.isEmpty()) {
            System.out.println("Defeat");
        } else {
            System.out.println("Last Iteration: " + lastIterationResult);
        }
    }

    public static void main(String[] args) {
        String str1 = "ababcc";
        String str2 = "abc";

        
        removeStepByStep(str1,str2);
    }
}