STRING PERMUTATIONS USING RECURSION AND A STACK (JAVA)

PURPOSE
Generates every arrangement of a string and shows how the recursive calls are pushed onto and popped off a stack.

FILES
StringPermutation.java  Recursive method, result list, stack and trace log.
PermutationTest.java    Reads a string and prints the results and trace.
run.cmd                 Compiles and runs the program on Windows.

HOW IT WORKS
permuteString() keeps a prefix (letters chosen) and the remaining letters. Each call is pushed onto the stack, then it tries every remaining letter in turn. When none remain, the prefix is saved as a permutation. The call is popped before returning, so the stack ends empty. The trace is indented to show the depth.

NOTES
A string of n characters gives n! results (3 gives 6, 5 gives 120), so use short strings. Repeated characters give repeated permutations.

HOW TO RUN
Double-click run.cmd, or type:
  javac *.java
  java PermutationTest
