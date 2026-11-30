package com.tristack;

public class RpdTest {

    public static void main(String[] args) {

        Rod rodA = new Rod("Rod A");

        rodA.push_Disk(new Disk(3));
        rodA.push_Disk(new Disk(2));
        rodA.push_Disk(new Disk(1));

        System.out.println(rodA);

        System.out.println("Top disk: " + rodA.peek_Disk());

        System.out.println("Removed: " + rodA.pop_Disk());

        System.out.println(rodA);
    }
}