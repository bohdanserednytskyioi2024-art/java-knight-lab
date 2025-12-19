package ua.lpnu.knight.model;

public class Armor extends Ammunition {
    private int defense;

    public Armor(String name, double weight, double price, int defense) {
        super(name, weight, price);
        this.defense = defense;
    }

    @Override
    public String toString() {
        return super.toString() + " | Захист: " + defense;
    }
}