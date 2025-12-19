package ua.lpnu.knight;

import ua.lpnu.knight.command.*; // Імпорт меню
import ua.lpnu.knight.model.*;   // Імпорт Armor, Weapon, Knight
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Knight knight = new Knight();
        Menu menu = new Menu();
        Scanner scanner = new Scanner(System.in);

        menu.register("1. Екіпірувати", () -> {
            knight.equip(new Armor("Шолом", 2.5, 150.0, 10));
            knight.equip(new Armor("Лати", 15.0, 500.0, 50));
            knight.equip(new Weapon("Меч", 3.0, 1200.0, 90));
            System.out.println("Готово!");
        });

        menu.register("2. Показати", knight::showEquipment);

        menu.register("3. Вартість", () -> {
            System.out.println("Вартість: " + knight.calculateTotalCost());
        });

        menu.register("4. Сортувати", () -> {
            knight.sortByWeight();
            System.out.println("Відсортовано!");
        });

        menu.register("5. Пошук", () -> {
            System.out.print("Мін ціна: ");
            double min = Double.parseDouble(scanner.nextLine());
            System.out.print("Макс ціна: ");
            double max = Double.parseDouble(scanner.nextLine());
            List<Ammunition> res = knight.findByPrice(min, max);
            res.forEach(System.out::println);
        });

        menu.register("0. Вихід", () -> System.exit(0));

        menu.run();
    }
}