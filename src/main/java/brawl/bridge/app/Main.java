package brawl.bridge.app;

import brawl.bridge.abstraction.*;
import brawl.bridge.implementor.*;

public final class Main {
    public static void main(String[] args) {

        AttackStyle poison   = new PoisonMistAttack();
        AttackStyle precision = new PrecisionStrikeAttack();


        Brawler emz   = new Emz(poison);
        Brawler kenji = new Kenji(precision);

        System.out.println("=== Round 1 ===");
        emz.performAttack();
        kenji.performAttack();

        System.out.println("\n=== Round 2 (swap styles) ===");
        emz.setAttackStyle(precision);
        kenji.setAttackStyle(poison);
        emz.performAttack();
        kenji.performAttack();

        System.out.println("\n=== Cease fire ===");
        emz.cease();
        kenji.cease();
    }
}
