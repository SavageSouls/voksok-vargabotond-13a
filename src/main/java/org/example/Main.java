package org.example;

import java.io.IOException;

public class Main {
    private static ValasztasHandler handler;
    public static void main(String[] args) throws IOException {
        handler = new ValasztasHandler();

        System.out.println("1. feladat: Voksok\n");
        handler.readFile("sourceFiles/voksok.txt");
    }
}
