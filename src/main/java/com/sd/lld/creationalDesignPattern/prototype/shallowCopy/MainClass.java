package com.sd.lld.creationalDesignPattern.prototype.shallowCopy;

public class MainClass {

    public static void main(String[] args) {

        WeaponShallow sword = new WeaponShallow("Sword", 50);

        WarriorShallow original = new WarriorShallow("Warrior", 100, sword);

        WarriorShallow copyS =  original.shallowCopy();
        copyS.weapon.damage = 200;

        //Because both Warrior objects are pointing to the same Weapon object.
        System.out.println(original.weapon.damage);
        System.out.println(copyS.weapon.damage);

       // Because we created a completely new Weapon object while cloning the Warrior.
        WarriorShallow copyD =  original.deepCopy();
        copyD.weapon.damage = 11;

        System.out.println(original.weapon.damage);
        System.out.println(copyD.weapon.damage);


    }
}
