package com.sd.lld.creationalDesignPattern.factoryMethod;
//lecture -09
// here factory is also having abstraction i.e it's concreate classes prepare the product(instantiate the class)
interface BurgerF{
    void prepare();
}

class BasicBurgerFM implements BurgerF{

    @Override
    public void prepare() {
        System.out.println("Prepare Basic burger");
    }
}

class StandardBurgerFM implements BurgerF{

    @Override
    public void prepare() {
        System.out.println("Prepare Standard burger");
    }
}

class PremiumBurgerFM implements  BurgerF{

    @Override
    public void prepare() {
        System.out.println("Prepare Premium burger");
    }
}

class BasicWheatBurgerFM implements BurgerF{

    @Override
    public void prepare() {
        System.out.println("Prepare Basic Wheat burger");
    }
}

class StandardWheatBurgerFM implements BurgerF{

    @Override
    public void prepare() {
        System.out.println("Prepare Standard Wheat burger");
    }
}
class PremiumWheatBurgerFM implements BurgerF{

    @Override
    public void prepare() {
        System.out.println("Prepare Premium Wheat burger");
    }
}

interface BurgerFactoryFM{
    BurgerF createBurger(String type);
}

class SinghBurger implements  BurgerFactoryFM{

    @Override
    public BurgerF createBurger(String type) {
        if(type.equalsIgnoreCase("basic")){
            return  new BasicBurgerFM();
        }else if(type.equalsIgnoreCase("standard")){
            return new StandardBurgerFM();
        }else if(type.equalsIgnoreCase("premium")) {
            return new PremiumBurgerFM();
        }else{
            System.out.println("Invalid burger type!");
            return null;
        }
    }
}

class KingBurger implements  BurgerFactoryFM{


    @Override
    public BurgerF createBurger(String type) {
        if(type.equalsIgnoreCase("basic")){
            return  new BasicWheatBurgerFM();
        }else if(type.equalsIgnoreCase("standard")){
            return new StandardWheatBurgerFM();
        }else if(type.equalsIgnoreCase("premium")) {
            return new PremiumWheatBurgerFM();
        }else{
            System.out.println("Invalid burger type!");
            return null;
        }
    }
}
public class FactoryMethod {

    public static void main(String[] args) {

        String type = "standard";
        BurgerFactoryFM burgerFactoryFM = new KingBurger();
        BurgerF burger =  burgerFactoryFM.createBurger(type);
        if(burger != null){
            burger.prepare();
        }
    }
}
