import java.util.ArrayList;
import java.util.Scanner;

// Abstraction: a general consumer. Each type decides its own rate.
abstract class Consumer {
    private String id;      // Encapsulation: private data
    private String name;
    private int units;

    Consumer(String id, String name, int units) {
        this.id = id;
        this.name = name;
        this.units = units;
    }

    String getId() { return id; }
    String getName() { return name; }
    int getUnits() { return units; }

    abstract double ratePerUnit();

    double bill() { return units * ratePerUnit(); }
}

// Inheritance + polymorphism
class Household extends Consumer {
    Household(String id, String name, int units) { super(id, name, units); }
    @Override double ratePerUnit() { return 8.0; }
}

class Commercial extends Consumer {
    Commercial(String id, String name, int units) { super(id, name, units); }
    @Override double ratePerUnit() { return 15.0; }
}

public class WaterBilling {
    private static final ArrayList<Consumer> consumers = new ArrayList<>();
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add  2.List bills  3.Search  4.Total  5.Exit");
            switch (read("Choice: ")) {
                case "1": add(); break;
                case "2": list(); break;
                case "3": search(); break;
                case "4": total(); break;
                case "5": return;
                default: System.out.println("Invalid choice");
            }
        }
    }

    private static String read(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }

    private static Consumer find(String id) {
        for (Consumer c : consumers) {
            if (c.getId().equalsIgnoreCase(id)) return c;  // compare content, not ==
        }
        return null;
    }

    private static void add() {
        String id = read("Consumer ID: ");
        if (id.isEmpty() || find(id) != null) {
            System.out.println("ID is empty or already used");
            return;
        }
        String name = read("Name: ");
        String type = read("Type (H = household, C = commercial): ");
        if (!type.equalsIgnoreCase("H") && !type.equalsIgnoreCase("C")) {
            System.out.println("Type must be H or C");
            return;
        }
        try {
            int units = Integer.parseInt(read("Units used: "));
            if (units < 0) {
                System.out.println("Units cannot be negative");
                return;
            }
            consumers.add(type.equalsIgnoreCase("H")
                    ? new Household(id, name, units)
                    : new Commercial(id, name, units));
            System.out.println("Added");
        } catch (NumberFormatException e) {
            System.out.println("Units must be a whole number");
        }
    }

    private static void print(Consumer c) {
        System.out.println(c.getId() + " | " + c.getName() + " | " + c.getUnits()
                + " units | Rs." + c.bill());
    }

    private static void list() {
        if (consumers.isEmpty()) System.out.println("No consumers yet");
        for (Consumer c : consumers) print(c);
    }

    private static void search() {
        Consumer c = find(read("Consumer ID: "));
        if (c == null) System.out.println("Not found");
        else print(c);
    }

    private static void total() {
        double sum = 0;
        for (Consumer c : consumers) sum += c.bill();
        System.out.println("Total billed: Rs." + sum);
    }
}
