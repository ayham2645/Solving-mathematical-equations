package com.mycompany.aproject;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Calculator extends JFrame 
{

    JLabel    lblEq1, lblEq2, lblX;
    JTextField txt1, txt2, txtX, txtEv;
    JButton   btnCalc, btnEval;
    JComboBox<Character> box1;
    JComboBox<String>    box2;
    JTextArea txtres;

    BST    resultBST = null;
    String infix     = "";

    public Calculator(String title) throws HeadlessException
    {
        super(title);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 360);
        setLocation(350, 250);
        setLayout(new GridLayout(3, 1));

        // ---- email validation on startup ----
        boolean valid = false;
        while (!valid)
        {
            try {
                String str = JOptionPane.showInputDialog(this, "Enter your Email:");
                
                if (str == null) { System.exit(0); }
                
                String[] atParts  = str.split("@");
                String[] dotParts = atParts.length == 2 ? atParts[1].split("\\.") : new String[0];
                
                
                if (atParts.length == 2 && dotParts.length >= 2) 
                {
                    JOptionPane.showMessageDialog(this, "The email was successfully verified.!", "Info",
                            JOptionPane.INFORMATION_MESSAGE);
                    valid = true;
                }
                
                else
                {
                    JOptionPane.showMessageDialog(this, "Invalid email. Try again.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
            
            catch (Exception e) 
            {
                JOptionPane.showMessageDialog(this, "No input provided.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        // ---- labels & fields ----
        lblEq1 = new JLabel("Equation 1:");
        lblEq2 = new JLabel("Equation 2:");
        lblX   = new JLabel("X =");

        lblEq1.setOpaque(true); lblEq1.setBackground(new Color(255, 182, 193));
        lblEq2.setOpaque(true); lblEq2.setBackground(new Color(255, 182, 193));

        txt1   = new JTextField();
        txt2   = new JTextField();
        txtX   = new JTextField(6);
        txtEv  = new JTextField();
        txtEv.setEditable(false);
        txtres = new JTextArea();
        txtres.setEditable(false);
        txtres.setLineWrap(true);

        // ---- operation selector ----
        box1 = new JComboBox<>(new Character[]{'+', '-', '*'});

        // ---- shape selector ----
        box2 = new JComboBox<>(new String[]{"Infix", "Postfix", "Prefix"});
        box2.addActionListener(e -> displayShape());

        // ---- Calculate button ----
        btnCalc = new JButton("Calculate");
        btnCalc.addActionListener(e -> calculate());

        // ---- Evaluate button ----
        btnEval = new JButton("Evaluate (substitute X)");
        btnEval.addActionListener(e -> evaluate());

        // ---- Panel 1: inputs ----
        JPanel p1 = new JPanel(new GridLayout(2, 2, 4, 4));
        p1.setBorder(BorderFactory.createTitledBorder("Equations"));
        p1.add(lblEq1); p1.add(txt1);
        p1.add(lblEq2); p1.add(txt2);
        add(p1);

        // ---- Panel 2: operation + result ----
        JPanel p2wrap = new JPanel(new BorderLayout(4, 4));
        JPanel p2top  = new JPanel(new GridLayout(1, 3, 4, 4));
        p2top.add(box1);
        p2top.add(btnCalc);
        p2top.add(box2);
        p2wrap.setBorder(BorderFactory.createTitledBorder("Result"));
        p2wrap.add(p2top, BorderLayout.NORTH);
        p2wrap.add(new JScrollPane(txtres), BorderLayout.CENTER);
        add(p2wrap);

        // ---- Panel 3: evaluate ----
        JPanel p3 = new JPanel(new GridLayout(1, 4, 4, 4));
        p3.setBorder(BorderFactory.createTitledBorder("Substitute X"));
        p3.add(lblX);
        p3.add(txtX);
        p3.add(btnEval);
        p3.add(txtEv);
        add(p3);

        setVisible(true);
    }

    // ---- parse + compute ----
    private void calculate()
    {
        
        try {
            String eq1Str = txt1.getText().trim();
            String eq2Str = txt2.getText().trim();

            if (eq1Str.isEmpty() || eq2Str.isEmpty())
            {
                JOptionPane.showMessageDialog(this,
                    "Please enter both equations.", "Input Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            LinkedList list1 = ConsoleUI.parseEquation(eq1Str);
            LinkedList list2 = ConsoleUI.parseEquation(eq2Str);

            char op = (char) box1.getSelectedItem();
            if      (op == '+') resultBST = equationOperations.sum(list1, list2);
            else if (op == '-') resultBST = equationOperations.subtract(list1, list2);
            else                resultBST = equationOperations.multiplication(list1, list2);

            infix = resultBST.toInfix();
            txtres.setText(infix);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage(), "Calculation Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---- display Infix / Postfix / Prefix ----
    private void displayShape() {
        if (infix == null || infix.trim().isEmpty()) return;
        try {
            String sel = (String) box2.getSelectedItem();
            switch (sel) {
                case "Infix":
                    txtres.setText(infix);
                    break;
                case "Postfix":
                    txtres.setText(toPostfix(infix));
                    break;
                case "Prefix":
                    txtres.setText(toPrefix(infix));
                    break;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Conversion error: " + ex.getMessage(), "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---- evaluate ----
    private void evaluate() {
        if (resultBST == null) {
            JOptionPane.showMessageDialog(this,
                "Please calculate an equation first.", "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            double x   = Double.parseDouble(txtX.getText().trim());
            double ans = resultBST.evaluate(x);
            txtEv.setText(formatNum(ans));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Invalid value for X.", "Input Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================================================================
    //  Infix -> Postfix (shunting-yard on tokens)
    // ================================================================
    private String toPostfix(String inf) {
        StringBuilder out = new StringBuilder();
        stack stk = new stack();
        for (String tok : tokenize(inf)) {
            if (isOperand(tok)) {
                out.append(tok).append(" ");
            } else if (isOp(tok)) {
                while (!stk.isEmpty() && isOp((String) stk.peek())
                        && prec((String) stk.peek()) >= prec(tok))
                    out.append(stk.pop()).append(" ");
                stk.push(tok);
            }
        }
        while (!stk.isEmpty()) out.append(stk.pop()).append(" ");
        return out.toString().trim();
    }

    private String toPrefix(String inf) {
        StringBuilder rev = new StringBuilder(inf).reverse();
        for (int i = 0; i < rev.length(); i++) {
            if      (rev.charAt(i) == '(') rev.setCharAt(i, ')');
            else if (rev.charAt(i) == ')') rev.setCharAt(i, '(');
        }
        String[] parts = toPostfix(rev.toString()).trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = parts.length - 1; i >= 0; i--)
            sb.append(parts[i]).append(i > 0 ? " " : "");
        return sb.toString();
    }

    private String[] tokenize(String s) {
        s = s.replaceAll("(?<=[^\\s])([+\\-*/])", " $1 ");
        s = s.replaceAll("([+\\-*/])(?=[^\\s])",  "$1 ");
        return s.trim().split("\\s+");
    }

    private boolean isOperand(String s) { return !isOp(s) && !s.equals("(") && !s.equals(")"); }
    private boolean isOp(String s)      { return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/"); }
    private int     prec(String s)      { return (s.equals("+") || s.equals("-")) ? 1 : 2; }

    private String formatNum(double v)  { return v == (long) v ? String.valueOf((long) v) : String.valueOf(v); }
}
