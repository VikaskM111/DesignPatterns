package com.sd.lld.creationalDesignPattern.prototype.shallowCopy;

public class WarriorShallow {

    String name;
    int health;
    WeaponShallow weapon;

    public WarriorShallow(String name, int health, WeaponShallow weapon) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
    }

    //shallowCopy
    public WarriorShallow shallowCopy(){
        return new WarriorShallow(this.name, this.health, this.weapon);
    }

    // Deep copy
    public WarriorShallow deepCopy() {

        WeaponShallow newWeapon = new WeaponShallow(this.weapon.name, this.weapon.damage);
        return new WarriorShallow(this.name, this.health, newWeapon);
    }
}
