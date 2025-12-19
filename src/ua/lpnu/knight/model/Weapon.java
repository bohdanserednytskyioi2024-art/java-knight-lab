package ua.lpnu.knight.model;

public class Weapon extends Ammunition {
    private int damage;

    public Weapon(String name, double weight, double price, int damage) {
        super(name, weight, price);
        this.damage = damage;
    }

    @Override
    public String toString() {
        return super.toString() + " | Шкода: " + damage;
    }
}