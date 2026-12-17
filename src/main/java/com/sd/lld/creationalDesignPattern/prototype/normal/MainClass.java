package com.sd.lld.creationalDesignPattern.prototype.normal;

public class MainClass {

    public static void main(String[] args) {

        Warrior original = new Warrior("Warrior", 100, "Sword");

        Warrior warrior1 = original.clone();
        Warrior warrior2 = original.clone();

        warrior1.display();
        warrior2.display();
    }
}
