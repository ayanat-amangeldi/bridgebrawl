package brawl.bridge.implementor;

public final class PrecisionStrikeAttack implements AttackStyle {
    @Override
    public void attack(String brawlerName) {
        System.out.println(brawlerName + " executes a PRECISE STRIKE!");
    }
}
