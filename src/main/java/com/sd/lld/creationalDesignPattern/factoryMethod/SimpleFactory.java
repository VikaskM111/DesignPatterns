package com.sd.lld.creationalDesignPattern.factoryMethod;

interface Burger{
    void prepare();
}

class BasicBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Simple burger");
    }
}

class StandardBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Standard burger");
    }
}

class PremiumBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Standard burger");
    }
}

class BurgerFactory{

    public Burger createBurger(String type) {

        if(type.equalsIgnoreCase("basic")){
            return new BasicBurger();
        }else if(type.equalsIgnoreCase("standard")){
            return new StandardBurger();
        }else if(type.equalsIgnoreCase("premium")){
            return new PremiumBurger();
        }else{
            System.out.println("Invalid burger type!");
            return null;
        }
    }
}

public class SimpleFactory {

    public static void main(String[] args) {

        String type = "standard";
        BurgerFactory burgerFactory =  new BurgerFactory();
        Burger burger =  burgerFactory.createBurger(type);
        if(burger != null){
            burger.prepare();
        }
    }
}
