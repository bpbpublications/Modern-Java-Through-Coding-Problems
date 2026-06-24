package com.learning.java.chapter2.behavioral.objectAdaptor;

public class ClientCode {
    public static void main(String[] args) 
    {        
        Adaptee adaptee = new Adaptee();

        // Calling request method on Target. 
        Target adapter = new Adapter(adaptee);
        adapter.request();
    }
}