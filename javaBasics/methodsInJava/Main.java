package javaBasics.methodsInJava;

public class Main {
    public static void main(String[] args) {
        fun(24, 6.5f);
        fun(23);
    }

    static void fun(int a){
        System.out.println("First function called!");
    }

    static void fun(int a, float b){
        System.out.println("Second function called!");
    }
}
