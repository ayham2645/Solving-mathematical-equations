package com.mycompany.aproject;

public class BST {

    private BSTNode root;

    // ---- inner node ----
    public static class BSTNode 
    {
        public double coefficient;
        public int    exponent;
        public BSTNode left, right;

        public BSTNode(double coefficient, int exponent) 
        {
            this.coefficient = coefficient;
            this.exponent    = exponent;
        }
    }

    public BST() { root = null; }

    // Insert or merge a term. If exponent already exists, add coefficients.
    public void insert(double coefficient, int exponent) {
        root = insertRec(root, coefficient, exponent);
    }

    private BSTNode insertRec(BSTNode node, double coeff, int exp) {
        if (node == null) return new BSTNode(coeff, exp);
        if (exp == node.exponent) 
        {
            node.coefficient += coeff;
        } 
        
        else if (exp > node.exponent) 
        {
            node.right = insertRec(node.right, coeff, exp);
        } else {
            node.left = insertRec(node.left, coeff, exp);
        }
        return node;
    }

    // Convert BST to LinkedList (in-order = ascending exponent)
    public LinkedList toLinkedList()
    {
        LinkedList list = new LinkedList();
        inOrder(root, list);
        return list;
    }

    private void inOrder(BSTNode node, LinkedList list) {
        if (node == null) return;
        inOrder(node.left, list);
        if (node.coefficient != 0)
            list.addLast(node.coefficient, node.exponent);
        inOrder(node.right, list);
    }

    // Convert BST to LinkedList in DESCENDING exponent order (for display)
    public LinkedList toLinkedListDescending() {
        LinkedList list = new LinkedList();
        reverseInOrder(root, list);
        return list;
    }

    private void reverseInOrder(BSTNode node, LinkedList list) {
        if (node == null) return;
        reverseInOrder(node.right, list);
        if (node.coefficient != 0)
            list.addLast(node.coefficient, node.exponent);
        reverseInOrder(node.left, list);
    }

    // Build a BST from a LinkedList
    public static BST fromLinkedList(LinkedList list) 
    {
        BST bst = new BST();
        for (int i = 0; i < list.size(); i++)
            bst.insert(list.getCoefficient(i), list.getExponent(i));
        return bst;
    }

    // Evaluate: substitute x with a value
    public double evaluate(double x) {
        return evaluateRec(root, x);
    }

    private double evaluateRec(BSTNode node, double x) {
        if (node == null) return 0;
        return node.coefficient * Math.pow(x, node.exponent)
             + evaluateRec(node.left,  x)
             + evaluateRec(node.right, x);
    }

    // Pretty-print a term
    private static String termToString(double coeff, int exp) 
    {
        String c;
        if (coeff == (long) coeff) c = String.valueOf((long) coeff);
        else                       c = String.valueOf(coeff);

        if (exp == 0) return c;
        if (exp == 1) return c + "X";
        return c + "X^" + exp;
    }

    // Build a clean infix string from descending-order list
    public String toInfix() {
        LinkedList list = toLinkedListDescending();
        if (list.size() == 0) return "0";
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < list.size(); i++)
        {
            double c = list.getCoefficient(i);
            int    e = list.getExponent(i);
            
            
            if (i == 0) 
            {
                sb.append(termToString(c, e));
            } 
            else
            {
                if (c < 0) sb.append(" - ").append(termToString(-c, e));
                else        sb.append(" + ").append(termToString(c, e));
            }
        }
        return sb.toString();
    }
}
