package brawl.bridge.implementor;

public final class PoisonMistAttack implements AttackStyle {
    @Override
    public void attack(String brawlerName) {
        System.out.println(brawlerName + " releases a POISON MIST cloud!");
    }
}
