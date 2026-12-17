package com.sd.lld.creationalDesignPattern.singleton;

class AppConfigThreadSafe {
    // volatile prevents threads from reading a half-initialized object
    private static volatile AppConfigThreadSafe instance;

    private AppConfigThreadSafe() {}

    public static AppConfigThreadSafe getInstance() {
        if (instance == null) { // 1. Fast check without locking
            synchronized (AppConfigThreadSafe.class) { // 2. Lock only on first creation
                if (instance == null) {
                    instance = new AppConfigThreadSafe();
                }
            }
        }
        return instance;
    }
}

/**• Thread Safety (Yes): Putting synchronized on the method signature locks the entire AppConfig.class. If two threads call getInstance() at the exact same moment, one waits while the other creates the instance, guaranteeing only one object is ever created.
 • Performance Trade-off (Slower): Because the entire method is synchronized, every single call to getInstance() acquires and releases a lock—even after the object has already been initialized. In high-traffic multi-threaded apps, this creates unnecessary waiting (bottlenecks).

 How to Make It Faster (Double-Checked Locking)

 To keep it thread-safe without slowing down every call after initialization, lock only the creation block and mark instance as volatile:**/

