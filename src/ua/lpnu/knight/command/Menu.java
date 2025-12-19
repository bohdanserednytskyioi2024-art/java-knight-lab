package ua.lpnu.knight.command;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu {
    private Map<String, Command> menuItems = new LinkedHashMap<>();

    public void register(String key, Command command) {
        menuItems.put(key, command);
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- MENU ---");
            menuItems.keySet().forEach(System.out::println);
            System.out.print("Вибір: ");
            String choice = scanner.nextLine();
            
            // Шукаємо команду, яка починається з введеної цифри/тексту
            boolean found = false;
            for (Map.Entry<String, Command> entry : menuItems.entrySet()) {
                if (entry.getKey().startsWith(choice)) {
                    entry.getValue().execute();
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Невірний вибір!");
        }
    }
}