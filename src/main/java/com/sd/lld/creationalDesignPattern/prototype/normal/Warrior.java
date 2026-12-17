package com.sd.lld.creationalDesignPattern.prototype.normal;

public class Warrior implements Prototype {

    public String name;
    public int health;
    public String weapon;

    public Warrior(String name, int health, String weapon) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
    }


    @Override
    public Warrior clone() {
        //We are creating a new object using the existing object's properties.
        return new Warrior(this.name, this.health, this.weapon);
    }

    public void display(){
        System.out.println(name + " "+ health + " "+weapon );
    }
}
