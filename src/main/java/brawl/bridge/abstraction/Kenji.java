package brawl.bridge.abstraction;

import brawl.bridge.implementor.AttackStyle;

public final class Kenji extends Brawler {
    public Kenji(AttackStyle attackStyle) { super("Kenji", attackStyle); }

    @Override protected void battleCallout() { System.out.println("[Kenji] Precision above all."); }
    @Override protected void afterAttack()   { System.out.println("[Kenji] Target neutralized."); }
}
