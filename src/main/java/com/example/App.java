package com.example;

public class App {
    public static void main(String[] args) {
        int x = 10;
        if (x == 10) {
            System.out.println("Bonjour");
        }
        // Code smell : variable non utilisée
        int y = 20;
        System.out.println("Au revoir");
    }
}
