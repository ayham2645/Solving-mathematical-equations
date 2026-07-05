package com.mycompany.aproject;


public class Node {
  
    private double coefficient;
    private int exponent;
    private Node next;

    public Node(double coefficient, int exponent) {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }
    
    
    
    public Node(double coefficient,int exponent, Node next) {
        this.coefficient = coefficient;
        this.exponent=exponent;
        this.next = next;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public int getExponent() {
        return exponent;
    }

    public Node getNext() {
        return next;
    }

    public void setCoefficient(double coefficient) {
        this.coefficient = coefficient;
    }

    public void setExponent(int exponent) {
        this.exponent = exponent;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "Node{" + "coefficient=" + coefficient + ", exponent=" + exponent + ", next=" + next + '}';
    }

    

    
}
