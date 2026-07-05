package com.mycompany.aproject;

public class equationOperations {

    // ------------------------------------------------------------------ sum
    public static BST sum(LinkedList list1, LinkedList list2) {
        BST bst = new BST();
        for (int i = 0; i < list1.size(); i++)
            bst.insert(list1.getCoefficient(i), list1.getExponent(i));
        for (int i = 0; i < list2.size(); i++)
            bst.insert(list2.getCoefficient(i), list2.getExponent(i));
        return bst;
    }

    // --------------------------------------------------------------- subtract
    public static BST subtract(LinkedList list1, LinkedList list2) {
        BST bst = new BST();
        for (int i = 0; i < list1.size(); i++)
            bst.insert(list1.getCoefficient(i), list1.getExponent(i));
        for (int i = 0; i < list2.size(); i++)
            bst.insert(-list2.getCoefficient(i), list2.getExponent(i));
        return bst;
    }

    // ----------------------------------------------------------- multiplication
    public static BST multiplication(LinkedList list1, LinkedList list2) {
        BST bst = new BST();
        for (int i = 0; i < list1.size(); i++) {
            double c1 = list1.getCoefficient(i);
            int    e1 = list1.getExponent(i);
            for (int j = 0; j < list2.size(); j++) {
                double c2 = list2.getCoefficient(j);
                int    e2 = list2.getExponent(j);
                bst.insert(c1 * c2, e1 + e2);
            }
        }
        return bst;
    }
}
