package com.indivaragroup.collection.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class ContohStackDeque {
    public static void main(String[] args) {
        Deque stack = new ArrayDeque<>();

        // Push data seperti menumpuk buku
        stack.push("Buku 1");
        stack.push("Buku 2");
        stack.push("Buku 3");

        System.out.println("Tumpukan: " + stack);

        // Pop data satu per satu (LIFO)
        while (!stack.isEmpty()) {
            System.out.println("Keluar: " + stack.pop());
        }
    }
}
