package com.tristack;

public class Disk {
    
    private final int size;

    public Disk (int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Disk sizze must be greater than zero.");
        }

        this.size = size;
    }

    public int get_Size() {
        return size;
    }

    @Override
    public String toString() {
        return "Disk size: " + size;
    }
}

