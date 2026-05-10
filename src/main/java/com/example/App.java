package com.example;
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello Maven" );
        System.out.println("This is a simple realworld example");
        int a=5;
        int b=10;
        System.out.println("sum of"+a+"and"+b+"is"+sum(a,b));
    }
    public static int sum(int a,int b) {
          return a+b;
    }  
}
