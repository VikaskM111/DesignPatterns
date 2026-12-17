package com.sd.lld.creationalDesignPattern.singleton;

/**The Singleton design pattern is a creational pattern in Java that ensures a class
 * has only one instance across the entire Java Virtual Machine (JVM) while providing
 * a single global access point to that instance.**/
public class SingletonDemo {

    public static void main(String[] args) {

        AppConfig config1 =  AppConfig.getInstance();
        AppConfig config2 =  AppConfig.getInstance();

        config1.setAppName("NewApp");
        System.out.println("Config 1 App Name: " + config1.getAppName());
        System.out.println("Config 2 App Name: " + config2.getAppName());
        System.out.println(config1 == config2);
    }
}
