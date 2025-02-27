import java.util.*;
import java.io.*;

class WhateverException extends Exception {}

public class Demo2 {
    // doX has 2 options handle or declare
    public static void doX() {
        try {
        Scanner sc = new Scanner(new File("abc.txt"));
        } catch (FileNotFoundException e) {
        }
    } 

    public static void main(String[] args) {
        // caller need not do anything, handled within doX();
        doX();
    }
}
