// Student name: Mohammad Aly Sbeity
// Student id: 10121897

import java.util.HashMap;
import java.util.Stack;

public class CFG {
    // array of characters representing the variables
    String[] variables;

    // array of characters representing the terminals
    String[] terminals;

    // Hashmap of rules, such that each rules is an entry.
    // The key is the variable and the value is the string the variable generates
    HashMap<String,String> rules;

    // Initialize a new CFG object
    CFG(String[] variables, String[] terminals, HashMap<String,String> rules) {
        this.variables = variables;
        this.terminals = terminals;
        this.rules = rules;
    }

    // Returns a string containing the variables of the CFG
    public String getVariables() {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < variables.length; i++) {
            if (i != variables.length - 1) {
                str.append(variables[i]).append(", ");
            } else {
                str.append(variables[i]);
            }
        }

        return str.toString();
    }

    // Returns a string containing the terminals of the CFG
    public String getTerminals() {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < terminals.length; i++) {
            if (i != terminals.length - 1) {
                str.append(terminals[i]).append(", ");
            } else {
                str.append(terminals[i]);
            }
        }

        return str.toString();
    }

    // Returns a string representation of the rules of the CFG
    public String getRules() {
        return rules.toString();
    }

    // Returns true if the given string belongs to the set of variables,
    // false otherwise
    public boolean isVariable(String variable) {
        return rules.containsKey(variable);
    }

    // The below method takes in a word and checks if the CFG can generate the
    // given word or not
    public void canGenerate(String word) {
        Stack<String> stack = new Stack<>();

        // Push the start symbol onto the stack
        // (By convention, the start variable is always S)
        stack.push("S");

        System.out.println();
        System.out.println("Pushed start symbol onto stack: " + stack);
        System.out.println();

        // Integer to keep track of the position in the input word
        int index = 0;

        while (!stack.isEmpty()) {
            // Pop the top element from the stack
            String current = stack.pop();

            System.out.println();
            System.out.println("Popped symbol from stack: " + current);
            System.out.println("Current stack: " + stack);
            System.out.println();

            // If the current symbol is a variable, check if it can be replaced
            if (current.length() == 1 && isVariable(current)) {
                // If the input is fully consumed, check if the variable can be replaced by epsilon
                if (index >= word.length()) {
                    // Get the rules of the current variable
                    String rule = rules.get(current);
                    String[] ruleParts = rule.split("\\|");

                    boolean foundEpsilon = false;

                    for (String s : ruleParts) {
                        if (s.equals("e")) {
                            // If epsilon is found, move to the next symbol
                            foundEpsilon = true;
                            break;
                        }
                    }

                    // If epsilon is not found, reject the string
                    if (!foundEpsilon) {
                        System.out.println("Reject: No rule matching for symbol " + current);
                        return;
                    }
                } else {
                    // If the input is not fully consumed, check if the variable can be replaced by a terminal

                    // Get the next character in the input word
                    char nextChar = word.charAt(index);

                    // Get the rules of the current variable
                    String rule = rules.get(current);
                    String[] ruleParts = rule.split("\\|");

                    boolean ruleApplied = false;
                    String appliedRule = "";

                    // Check if the variable can be replaced by a terminal
                    for (String s : ruleParts) {
                        if (s.charAt(0) == nextChar) {
                            ruleApplied = true;
                            appliedRule = s;
                            break;
                        }
                    }

                    // If the variable can be replaced by a terminal,
                    // push the right hand-side of the rule onto the stack in reverse order
                    if (ruleApplied) {
                        String[] symbols = appliedRule.split("");

                        System.out.println();
                        System.out.print("Pushing the following symbols: ");

                        // Push the right hand-side of the rule onto the stack in reverse order
                        for (int i = symbols.length - 1; i >= 0; i--) {
                            System.out.print(symbols[i] + " ");
                            stack.push(symbols[i]);
                        }

                        System.out.println();
                        System.out.println("Current stack: " + stack);
                        System.out.println();
                    } else {
                        // If the variable cannot be replaced by a terminal, check if it can be replaced by epsilon
                        boolean foundEpsilon = false;

                        for (String s : ruleParts) {
                            if (s.equals("e")) {
                                foundEpsilon = true;
                                break;
                            }
                        }

                        // If epsilon not found, reject the string
                        if (!foundEpsilon) {
                            System.out.println("Reject: No rule matching for symbol " + current);
                            return;
                        }
                    }
                }
            } else {
                // If the current symbol is a terminal

                // Check if the terminal matches the next character in the input word
                // and the input is not fully consumed
                if (index < word.length() && current.equals(String.valueOf(word.charAt(index)))) {
                    // If matches, move to the next symbol in the input word
                    index++;

                    System.out.println();
                    System.out.println("Matched terminal " + current + " with input " + word.charAt(index - 1));
                    System.out.println("Current stack: " + stack);
                    System.out.println();
                } else {
                    // Reject the string if the terminal does not match
                    System.out.println("Reject: Terminal mismatch for " + current);
                    return;
                }
            }
        }

        if (index == word.length()) {
            // Accept the string if the stack is empty and the input is fully consumed
            System.out.println("Accept: String can be generated");
        } else {
            // Reject the string if the stack is not empty but the input is fully consumed
            System.out.println("Reject: Stack not empty after consuming all input");
        }
    }
}
