package org.example.ee_uppgifter;

public sealed interface Animal permits Dog, Cat {
    void makeSound();
}