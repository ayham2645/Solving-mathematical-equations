package com.mycompany.aproject;


public class LinkedList {
     Node head;
    int num=0;

    public LinkedList() {
    }

    public LinkedList(double coefficient,int exponent) {
        this.head = new Node(coefficient,exponent);
    }
    
    public boolean addFirst(double coefficient,int exponent){
    
    if(head==null){
        head=new Node(coefficient,exponent);
        num++;
    return true;}
    
    
    
     Node newNode=new Node(coefficient,exponent);
     
    newNode.setNext(head);
    head=newNode;
    
    num++;
    
    return true;
    }
    
   public boolean addLast(double coefficient,int exponent){
   
   if(head==null){
        head=new Node(coefficient,exponent);
        num++;
    return true;}
   
   Node w=new Node(coefficient,exponent);
   Node temp=head;
   
   while(temp.getNext()!=null){
   
      temp=temp.getNext();
   }
   temp.setNext(w);
   
   num++;
   return true;
   
   
   
   }
   
   public boolean addByIndex(double coefficient,int exponent,int index){
   if(head==null)
       return false;
   
   Node temp=head;
   Node newNode=new Node(coefficient,exponent);
   
   while(index>0 && temp!=null){
       temp=temp.getNext();
      index--;
   }
   
   if(index!=0)
       return false;
   
   newNode.setNext(temp.getNext());
   temp.setNext(newNode);
   
   num++;
   return true;
   }
   
   
   
   public Object removeByIndex(int index){
   if(head==null)
   return null;
   
   Node temp=head;
   Node tempPre=null;
   
   
   while(index>0 && temp!=null){
   tempPre=temp;
   temp=temp.getNext();
   index--;
   
   }
   
   if(index!=0)
   return null;
   
   tempPre.setNext(temp.getNext());
   num--;
   return temp.getCoefficient();
   
   }
   
   public int size(){
   
   return num;  
   }
   
    public double getCoefficient(int index){
   Node temp=head;
   while(index>0 && temp!=null){
   temp=temp.getNext();
   index--;
   
   }
   if(index !=0)
   return 0;
   
   return temp.getCoefficient();
   
   
   }
   
   
     public int getExponent(int index){
   Node temp=head;
   while(index>0 && temp!=null){
   temp=temp.getNext();
   index--;
   
   }
   if(index !=0)
   return 0;
   
   return temp.getExponent();
   
   
   }
     //A method used to arrange the resulting equation in order of decreasing exponents
     public void set(int index, double coeff, int exp) {
    if (index<0 || index>=size()) {
        System.out.println("index doesn't exist...try another one");
    }
    
    Node temp = head;
    for (int i=0; i<index; i++) {
        temp = temp.getNext();
    }
    
    temp.setCoefficient(coeff);
    temp.setExponent(exp);
}
   
   
   
}
