package com.mycompany.aproject;
import java.util.*;

public class stack {
    private ArrayList list;

    public stack() {
        list=new ArrayList();
    }
    public void push(Object data){
    list.add(data);
    
    }
    public Object pop(){
        if(! isEmpty())
    return list.remove(list.size()-1);
        else 
            return "can't remove: stack is Empty";
    
    }
    public Object peek(){
        if(!isEmpty())
    return list.get(list.size()-1);
        else
            return "can't remove: stack is Empty";
    
    }
    public int size(){
    
    return list.size();
    }
    
    public boolean isEmpty(){
    return list.size()==0?true:false;
    
    }
}
