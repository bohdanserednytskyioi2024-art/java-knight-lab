package ua.lpnu.knight.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Knight {
    private List<Ammunition> equipment = new ArrayList<>();

    public void equip(Ammunition item) {
        equipment.add(item);
    }

    public double calculateTotalCost() {
        return equipment.stream().mapToDouble(Ammunition::getPrice).sum();
    }

    public void sortByWeight() {
        Collections.sort(equipment);
    }

    public List<Ammunition> findByPrice(double min, double max) {
        return equipment.stream()
                .filter(a -> a.getPrice() >= min && a.getPrice() <= max)
                .collect(Collectors.toList());
    }

    public void showEquipment() {
        if (equipment.isEmpty()) {
            System.out.println("Лицар роздягнений.");
        } else {
            equipment.forEach(System.out::println);
        }
    }
}