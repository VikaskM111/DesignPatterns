package com.sd.lld.creationalDesignPattern.abstractFactory;

//here also factory is having concrete class. And they prepare multiple products.

interface Burger{
    void prepare();
}

class BasicBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Basic Burger");
    }
}

class StandardBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Standard Burger");
    }
}

class PremiumBurger implements  Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Premium Burger");
    }
}

class BasicWheatBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Basic Wheat Burger");
    }
}

class StandardWheatBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Standard Wheat Burger");
    }
}

class PremiumWheatBurger implements  Burger{

    @Override
    public void prepare() {
        System.out.println("Prepare Premium  Wheat Burger");
    }
}

interface GarlicBread{
    void prepare();
}

class BasicGarlicBread implements GarlicBread{

    @Override
    public void prepare() {
        System.out.println("Prepare basic Garlic bread");
    }
}

class CheeseGarlicBread implements GarlicBread{

    @Override
    public void prepare() {
        System.out.println("Prepare cheese Garlic bread");
    }
}

class BasicWheatGarlicBread implements GarlicBread {
    public void prepare() {
        System.out.println("Preparing Basic Wheat Garlic Bread with butter and garlic!");
    }
}

class CheeseWheatGarlicBread implements GarlicBread {
    public void prepare() {
        System.out.println("Preparing Cheese Wheat Garlic Bread with extra cheese and butter!");
    }
}

interface MealFactory{
    Burger createBurger(String type);
    GarlicBread createGarlicBread(String type);
}

class SinghBurger implements  MealFactory{

    @Override
    public Burger createBurger(String type) {
        if(type.equalsIgnoreCase("basic")){
            return  new BasicBurger();
        }else if(type.equalsIgnoreCase("standard")){
            return new StandardBurger();
        }else if(type.equalsIgnoreCase("premium")) {
            return new PremiumBurger();
        }else{
            System.out.println("Invalid burger type!");
            return null;
        }
    }

    @Override
    public GarlicBread createGarlicBread(String type) {
        if(type.equalsIgnoreCase("basic")){
            return  new BasicGarlicBread();
        }if(type.equalsIgnoreCase("cheese")){
            return  new CheeseGarlicBread();
        }else{
            System.out.println("Invalid Garlic bread type !");
            return  null;
        }
    }
}

class KingBurger implements  MealFactory{

    @Override
    public Burger createBurger(String type) {
        if(type.equalsIgnoreCase("basic")){
            return  new BasicWheatBurger();
        }else if(type.equalsIgnoreCase("standard")){
            return new StandardWheatBurger();
        }else if(type.equalsIgnoreCase("premium")) {
            return new PremiumWheatBurger();
        }else{
            System.out.println("Invalid burger type!");
            return null;
        }
    }

    @Override
    public GarlicBread createGarlicBread(String type) {
        if(type.equalsIgnoreCase("basic")){
            return  new BasicWheatGarlicBread();
        }if(type.equalsIgnoreCase("cheese")){
            return  new CheeseWheatGarlicBread();
        }else{
            System.out.println("Invalid Garlic bread type !");
            return  null;
        }
    }
}
public class AbstarctFactory {

    public static void main(String[] args) {

        String burgerType = "basic";
        String garlicBreadType = "cheese";

        MealFactory mealFactory =  new KingBurger();
        Burger burger =  mealFactory.createBurger(burgerType);
        GarlicBread garlicBread =  mealFactory.createGarlicBread(garlicBreadType);
        if(burger != null) {
           burger.prepare();
        }
        if(garlicBread != null){
            garlicBread.prepare();
        }
    }
}
