package ua.lpnu.knight.model;

public abstract class Ammunition implements Comparable<Ammunition> {
    private String name;
    private double weight;
    private double price;

    public Ammunition(String name, double weight, double price) {
        this.name = name;
        this.weight = weight;
        this.price = price;
    }

    public double getWeight() { return weight; }
    public double getPrice() { return price; }
    public String getName() { return name; }

    @Override
    public int compareTo(Ammunition o) {
        return Double.compare(this.weight, o.weight);
    }

    @Override
    public String toString() {
        return String.format("%-15s | Вага: %-5.1f | Ціна: %-5.1f", name, weight, price);
    }
}