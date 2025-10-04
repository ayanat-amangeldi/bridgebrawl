package brawl.bridge.implementor;


public interface AttackStyle {
    void attack(String brawlerName);
    default void stop() { System.out.println("… cease fire"); }
}
