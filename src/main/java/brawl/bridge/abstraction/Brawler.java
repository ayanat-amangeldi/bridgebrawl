package brawl.bridge.abstraction;

import brawl.bridge.implementor.AttackStyle;
import java.util.Objects;


public abstract class Brawler {
    private final String name;
    private AttackStyle attackStyle;

    protected Brawler(String name, AttackStyle attackStyle) {
        this.name = validate(name);
        this.attackStyle = Objects.requireNonNull(attackStyle, "attackStyle must not be null");
    }

    public final String getName() { return name; }


    public void setAttackStyle(AttackStyle attackStyle) {
        this.attackStyle = Objects.requireNonNull(attackStyle, "attackStyle must not be null");
    }


    public void performAttack() {
        battleCallout();
        attackStyle.attack(name);
        afterAttack();
    }

    public void cease() { attackStyle.stop(); }

    protected abstract void battleCallout();
    protected abstract void afterAttack();

    private static String validate(String n) {
        if (n == null || n.isBlank()) throw new IllegalArgumentException("name must not be blank");
        return n.trim();
    }
}
