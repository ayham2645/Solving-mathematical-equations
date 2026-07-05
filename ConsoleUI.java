package com.mycompany.aproject;

import java.util.Scanner;

public class ConsoleUI {

    private static final Scanner sc = new Scanner(System.in);

    public static void run() {
        System.out.println("========================================");
        System.out.println("   Math Equation Solver - Console Mode  ");
        System.out.println("========================================");
        
        boolean validEmail = false;
    while (!validEmail) 
    {
      System.out.print("\nEnter your Email: ");
      String email = sc.nextLine().trim();
      String[] atParts = email.split("@");
      String[] dotParts = atParts.length == 2 ? atParts[1].split("\\.") : new String[0];
      if (atParts.length == 2 && dotParts.length >= 2) {
          System.out.println("[Info] Email accepted! Welcome.");
          validEmail = true;
      }
      else
      {
          System.out.println("[Error] Invalid email. Please try again.");
      }
    }

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Perform operation on two equations");
            System.out.println("2. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            if (choice.equals("2")) {
                System.out.println("Goodbye!");
                break;
            }
            if (!choice.equals("1")) {
                System.out.println("[Error] Invalid choice. Please enter 1 or 2.");
                continue;
            }

            // ---------- read equations ----------
            System.out.println("\nEnter the first equation (e.g.  X^2 + 2X + 1):");
            System.out.print("> ");
            String eq1Str = sc.nextLine().trim();

            System.out.println("Enter the second equation (e.g.  3X^3 + X + 10):");
            System.out.print("> ");
            String eq2Str = sc.nextLine().trim();

            LinkedList list1, list2;
            try {
                list1 = parseEquation(eq1Str);
                list2 = parseEquation(eq2Str);
            }
            
            catch (Exception e) 
            {
                System.out.println("[Error] Could not parse equations: " + e.getMessage());
                continue;
            }

            // ---------- choose operation ----------
            System.out.println("\nChoose operation:");
            System.out.println("  1. Addition       (+)");
            System.out.println("  2. Subtraction    (-)");
            System.out.println("  3. Multiplication (*)");
            System.out.print("Choose: ");
            String opChoice = sc.nextLine().trim();

            BST resultBST;
            String opSymbol;
            try {
                switch (opChoice)
                {
                    case "1": case "+":
                        resultBST = equationOperations.sum(list1, list2);
                        opSymbol  = "+";
                        break;
                    case "2": case "-":
                        resultBST = equationOperations.subtract(list1, list2);
                        opSymbol  = "-";
                        break;
                    case "3": case "*":
                        resultBST = equationOperations.multiplication(list1, list2);
                        opSymbol  = "*";
                        break;
                    default:
                        System.out.println("[Error] Invalid operation.");
                        continue;
                }
            }
            catch (Exception e)
            {
                System.out.println("[Error] Operation failed: " + e.getMessage());
                continue;
            }

            String infix = resultBST.toInfix();
            System.out.println("\nResult (Infix): " + infix);

            // ---------- display shape ----------
            while (true) {
                System.out.println("\nDisplay result as:");
                System.out.println("  1. Infix");
                System.out.println("  2. Postfix");
                System.out.println("  3. Prefix");
                System.out.println("  4. Skip");
                System.out.print("Choose: ");
                String shapeChoice = sc.nextLine().trim();

                if (shapeChoice.equals("4")) break;

                try 
                {
                    switch (shapeChoice) {
                        case "1":
                            System.out.println("Infix  : " + infix);
                            break;
                        case "2":
                            System.out.println("Postfix: " + toPostfix(infix));
                            break;
                        case "3":
                            System.out.println("Prefix : " + toPrefix(infix));
                            break;
                        default:
                            System.out.println("[Error] Invalid choice.");
                    }
                } catch (Exception e) {
                    System.out.println("[Error] Could not convert: " + e.getMessage());
                }
                break;
            }

            // ---------- evaluate (substitute X) ----------
            System.out.print("\nSubstitute a value for X? (y/n): ");
            String evalChoice = sc.nextLine().trim().toLowerCase();
            if (evalChoice.equals("y")) {
                System.out.print("Enter the value of X: ");
                String xStr = sc.nextLine().trim();
                try 
                {
                    double x   = Double.parseDouble(xStr);
                    double ans = resultBST.evaluate(x);
                    System.out.println("Result when X = " + x + " : " + formatNumber(ans));
                } 
                
                catch (NumberFormatException e) 
                {
                    System.out.println("[Error] Invalid number: " + xStr);
                }
            }
        }
    }

    // ================================================================
    //  Equation parser  (e.g. "3X^3 + X + 10")
    // ================================================================
    public static LinkedList parseEquation(String eq) {
        LinkedList list = new LinkedList();
        // normalize: remove spaces, handle X/x the same way
        eq = eq.replaceAll("\\s+", "").replace("x", "X");

        // split on + or - while keeping the sign with the term
        // we'll walk character by character
        StringBuilder term = new StringBuilder();
        for (int i = 0; i < eq.length(); i++)
        {
            char c = eq.charAt(i);
            if ((c == '+' || c == '-') && i != 0)
            {
                if (term.length() > 0)
                    addTerm(term.toString(), list);
                term = new StringBuilder();
            }
            term.append(c);
        }
        if (term.length() > 0)
            addTerm(term.toString(), list);

        return list;
    }

    private static void addTerm(String t, LinkedList list)
    {
        t = t.trim();
        if (t.isEmpty()) return;

        int    xPos  = t.indexOf('X');
        int    expPos = t.indexOf('^');
        double coeff;
        int    exp;

        if (xPos == -1) {
            // constant term
            coeff = Double.parseDouble(t);
            exp   = 0;
        } else {
            // coefficient part
            String cStr = t.substring(0, xPos);
            if (cStr.isEmpty() || cStr.equals("+")) coeff = 1;
            else if (cStr.equals("-"))               coeff = -1;
            else                                     coeff = Double.parseDouble(cStr);

            // exponent part
            if (expPos == -1) {
                exp = 1;
            } else {
                exp = Integer.parseInt(t.substring(expPos + 1));
            }
        }
        list.addLast(coeff, exp);
    }

    // ================================================================
    //  Infix -> Postfix  (stack-based shunting-yard, string-level)
    // ================================================================
    private static String toPostfix(String infix) 
    {
        StringBuilder out   = new StringBuilder();
        stack         stk   = new stack();
        String[]      tokens = tokenize(infix);

        for (String tok : tokens) {
            if (isOperand(tok)) {
                out.append(tok).append(" ");
            } else if (isOperator(tok)) {
                while (!stk.isEmpty() && isOperator((String) stk.peek())
                        && precedence((String) stk.peek()) >= precedence(tok)) {
                    out.append(stk.pop()).append(" ");
                }
                stk.push(tok);
            } else if (tok.equals("(")) {
                stk.push(tok);
            } else if (tok.equals(")")) {
                while (!stk.isEmpty() && !stk.peek().equals("("))
                    out.append(stk.pop()).append(" ");
                if (!stk.isEmpty()) stk.pop();
            }
        }
        while (!stk.isEmpty()) out.append(stk.pop()).append(" ");
        return out.toString().trim();
    }

    // Prefix = reverse infix, compute postfix, reverse again
    private static String toPrefix(String infix) 
    {
        String rev      = reverseInfix(infix);
        String postfix  = toPostfix(rev);
        String[] parts  = postfix.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = parts.length - 1; i >= 0; i--)
            sb.append(parts[i]).append(i > 0 ? " " : "");
        return sb.toString();
    }

    private static String reverseInfix(String infix)
    
    {
        StringBuilder sb = new StringBuilder(infix).reverse();
        // swap brackets
        for (int i = 0; i < sb.length(); i++)
        {
            if      (sb.charAt(i) == '(') sb.setCharAt(i, ')');
            else if (sb.charAt(i) == ')') sb.setCharAt(i, '(');
        }
        return sb.toString();
    }

    // simple tokenizer: splits infix into terms and operators
    private static String[] tokenize(String infix) {
        // insert spaces around operators then split
        infix = infix.replaceAll("(?<=[^\\s])([+\\-*/])", " $1 ");
        infix = infix.replaceAll("([+\\-*/])(?=[^\\s])", "$1 ");
        return infix.trim().split("\\s+");
    }

    private static boolean isOperand(String s)
    {
        return !isOperator(s) && !s.equals("(") && !s.equals(")");
    }
    private static boolean isOperator(String s)
    {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
    }
    
    private static int precedence(String op)
    {
        if (op.equals("+") || op.equals("-")) return 1;
        if (op.equals("*") || op.equals("/")) return 2;
        return 0;
    }

    private static String formatNumber(double v)
    {
        if (v == (long) v) return String.valueOf((long) v);
        return String.valueOf(v);
    }
}
