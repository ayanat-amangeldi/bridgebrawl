package brawl.bridge.abstraction;

import brawl.bridge.implementor.AttackStyle;

public final class Emz extends Brawler {
    public Emz(AttackStyle attackStyle) { super("Emz", attackStyle); }

    @Override protected void battleCallout() { System.out.println("[Emz] Ugh, so toxic ✨"); }
    @Override protected void afterAttack()   { System.out.println("[Emz] Don’t breathe that in…"); }
}
