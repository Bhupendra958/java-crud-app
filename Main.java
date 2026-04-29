import java.util.*;

class Item {
    int id;
    String name;
    double price;
    int qty;

    Item(int id, String name, double price, int qty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Item> list = new ArrayList<>();

        // INSERT
        while (true) {
            System.out.print("Add item? (yes/no): ");
            String ch = sc.next();

            if (ch.equalsIgnoreCase("no"))
                break;

            System.out.print("Enter id: ");
            int id = sc.nextInt();

            boolean found = false;
            for (Item i : list) {
                if (i.id == id) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("Duplicate id!");
                continue;
            }

            sc.nextLine();
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter price: ");
            double price = sc.nextDouble();

            System.out.print("Enter qty: ");
            int qty = sc.nextInt();

            list.add(new Item(id, name, price, qty));
        }

        // DISPLAY
        System.out.println("\nItems:");
        for (Item i : list) {
            System.out.println(i.id + " " + i.name + " " + i.price + " " + i.qty);
        }

        // UPDATE
        System.out.print("\nUpdate item? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {

            System.out.print("Enter id: ");
            int id = sc.nextInt();

            for (Item i : list) {
                if (i.id == id) {
                    System.out.print("Update price or qty: ");
                    String op = sc.next();

                    if (op.equalsIgnoreCase("price")) {
                        System.out.print("New price: ");
                        i.price = sc.nextDouble();
                    } else {
                        System.out.print("New qty: ");
                        i.qty = sc.nextInt();
                    }
                }
            }
        }

        // DELETE
        System.out.print("\nDelete item? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {

            System.out.print("Enter id: ");
            int id = sc.nextInt();

            boolean removed = false;
            Iterator<Item> it = list.iterator();

            while (it.hasNext()) {
                if (it.next().id == id) {
                    it.remove();
                    removed = true;
                }
            }

            if (!removed)
                System.out.println("Item not found");
        }

        // FINAL DISPLAY
        System.out.println("\nFinal Items:");
        for (Item i : list) {
            System.out.println(i.id + " " + i.name + " " + i.price + " " + i.qty);
        }
    }
}