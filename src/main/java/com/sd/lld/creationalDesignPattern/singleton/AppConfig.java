package com.sd.lld.creationalDesignPattern.singleton;

//singleton class
public class AppConfig {

    private static AppConfig instance;
    private String appName;

    // Private constructor prevents instantiation from other classes
    private AppConfig(){
        this.appName = "JavaApp";

    }
    // Public static method providing global access to the instance
    public static AppConfig getInstance(){
        if(instance == null) {
            instance =  new AppConfig();
        }
        return  instance;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }
}
