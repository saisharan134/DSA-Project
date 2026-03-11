import java.util.*;

class Medicine {
    String name;
    int price;
    int quantity;

    Medicine(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

class CartItem {
    String name;
    int price;
    int quantity;

    CartItem(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

class Order {
    String date;
    int amount;
    List<CartItem> items;

    Order(String date, int amount, List<CartItem> items) {
        this.date = date;
        this.amount = amount;
        this.items = items;
    }
}

public class PharmacyDSA {

    static HashMap<String, Medicine> medicineMap = new HashMap<>();
    static HashMap<String, String> users = new HashMap<>();

    static Stack<CartItem> cartStack = new Stack<>();
    static Queue<Order> orderQueue = new LinkedList<>();
    static List<CartItem> cart = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadMedicines();

        while (true) {

            System.out.println("\n===== PRO PHARMACY LOGIN =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerUser();
                    break;

                case 2:
                    if (loginUser()) {
                        pharmacyMenu();
                    }
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }

    static void registerUser() {

        sc.nextLine();

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        if (users.containsKey(username)) {
            System.out.println("User already exists!");
            return;
        }

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        users.put(username, password);

        System.out.println("Registration successful!");
    }

    static boolean loginUser() {

        sc.nextLine();

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (users.containsKey(username) && users.get(username).equals(password)) {
            System.out.println("Login successful!");
            return true;
        }

        System.out.println("Invalid credentials!");
        return false;
    }

    static void pharmacyMenu() {

        while (true) {

            System.out.println("\n===== PRO PHARMACY SYSTEM =====");
            System.out.println("1. View Medicines");
            System.out.println("2. Add to Cart");
            System.out.println("3. Undo Last Cart Item");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Process Orders");
            System.out.println("7. Logout");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    viewMedicines();
                    break;

                case 2:
                    addToCart();
                    break;

                case 3:
                    undoCart();
                    break;

                case 4:
                    viewCart();
                    break;

                case 5:
                    checkout();
                    break;

                case 6:
                    processOrders();
                    break;

                case 7:
                    return;
            }
        }
    }

    static void loadMedicines() {

        medicineMap.put("paracetamol", new Medicine("Paracetamol", 20, 100));
        medicineMap.put("ibuprofen", new Medicine("Ibuprofen", 35, 80));
        medicineMap.put("aspirin", new Medicine("Aspirin", 25, 60));
        medicineMap.put("amoxicillin", new Medicine("Amoxicillin", 120, 70));
        medicineMap.put("azithromycin", new Medicine("Azithromycin", 150, 50));

        medicineMap.put("vitamin c", new Medicine("Vitamin C", 60, 90));
        medicineMap.put("vitamin d", new Medicine("Vitamin D", 80, 75));
        medicineMap.put("calcium tablet", new Medicine("Calcium Tablet", 95, 60));
        medicineMap.put("iron tablet", new Medicine("Iron Tablet", 85, 50));
        medicineMap.put("zinc tablet", new Medicine("Zinc Tablet", 70, 65));

        medicineMap.put("cough syrup", new Medicine("Cough Syrup", 75, 40));
        medicineMap.put("antacid syrup", new Medicine("Antacid Syrup", 90, 45));
        medicineMap.put("paracetamol syrup", new Medicine("Paracetamol Syrup", 65, 50));
        medicineMap.put("vitamin syrup", new Medicine("Vitamin Syrup", 85, 35));
        medicineMap.put("liver tonic", new Medicine("Liver Tonic", 120, 30));

        medicineMap.put("digital thermometer", new Medicine("Digital Thermometer", 250, 40));
        medicineMap.put("bp monitor", new Medicine("BP Monitor", 1500, 15));
        medicineMap.put("glucometer", new Medicine("Glucometer", 900, 20));
        medicineMap.put("pulse oximeter", new Medicine("Pulse Oximeter", 1200, 18));
        medicineMap.put("nebulizer", new Medicine("Nebulizer", 1800, 10));

        medicineMap.put("bandage", new Medicine("Bandage", 40, 100));
        medicineMap.put("cotton", new Medicine("Cotton", 30, 90));
        medicineMap.put("dettol", new Medicine("Dettol", 90, 70));
        medicineMap.put("savlon", new Medicine("Savlon", 85, 65));
        medicineMap.put("sanitizer", new Medicine("Hand Sanitizer", 60, 120));

        medicineMap.put("ors", new Medicine("ORS Powder", 25, 150));
        medicineMap.put("glucose", new Medicine("Glucose Powder", 55, 110));
        medicineMap.put("protein powder", new Medicine("Protein Powder", 750, 35));
        medicineMap.put("electrolyte", new Medicine("Electrolyte Powder", 45, 95));
 	medicineMap.put("eye drops", new Medicine("Eye Drops", 70, 60));
        medicineMap.put("ear drops", new Medicine("Ear Drops", 65, 55));
        medicineMap.put("nasal drops", new Medicine("Nasal Drops", 80, 50));

        medicineMap.put("pain spray", new Medicine("Pain Spray", 150, 45));
        medicineMap.put("burn ointment", new Medicine("Burn Ointment", 120, 40));
        medicineMap.put("antibiotic cream", new Medicine("Antibiotic Cream", 110, 38));
        medicineMap.put("skin lotion", new Medicine("Skin Lotion", 130, 42));

        medicineMap.put("pregnancy kit", new Medicine("Pregnancy Test Kit", 95, 50));
        medicineMap.put("covid kit", new Medicine("Covid Test Kit", 300, 25));
        medicineMap.put("mask", new Medicine("Surgical Mask", 10, 300));
        medicineMap.put("n95 mask", new Medicine("N95 Mask", 120, 120));
        medicineMap.put("gloves", new Medicine("Gloves Pack", 85, 90));

        medicineMap.put("hot water bag", new Medicine("Hot Water Bag", 180, 35));
        medicineMap.put("heating pad", new Medicine("Heating Pad", 600, 20));
        medicineMap.put("ice pack", new Medicine("Ice Gel Pack", 150, 30));
        medicineMap.put("medical tape", new Medicine("Medical Tape", 35, 100));
    }

    static void viewMedicines() {

        System.out.println("\n===== MEDICINE INVENTORY =====");

        int i = 1;

        for (Medicine m : medicineMap.values()) {

            System.out.println(i + ". " + m.name +
                    " | Price: Rs." + m.price +
                    " | Stock: " + m.quantity);

            i++;
        }

        System.out.println("\nTotal Medicines: " + medicineMap.size());
    }

    static void addToCart() {

        sc.nextLine();

        System.out.print("Enter medicine name: ");
        String name = sc.nextLine().toLowerCase();

        if (!medicineMap.containsKey(name)) {
            System.out.println("Medicine not found");
            return;
        }

        Medicine m = medicineMap.get(name);

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (qty > m.quantity) {
            System.out.println("Not enough stock");
            return;
        }

        m.quantity -= qty;

        CartItem item = new CartItem(m.name, m.price, qty);

        cart.add(item);
        cartStack.push(item);

        System.out.println("Added to cart");
    }

    static void undoCart() {

        if (cartStack.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }

        CartItem item = cartStack.pop();
        cart.remove(cart.size() - 1);

        Medicine m = medicineMap.get(item.name.toLowerCase());
        m.quantity += item.quantity;

        System.out.println("Removed: " + item.name);
    }

    static void viewCart() {

        int total = 0;

        System.out.println("\n===== CART =====");

        for (CartItem c : cart) {

            int cost = c.price * c.quantity;
            total += cost;

            System.out.println(c.name + " x" + c.quantity + " = Rs." + cost);
        }

        System.out.println("Total = Rs." + total);
    }

    static void checkout() {

        if (cart.isEmpty()) {
            System.out.println("Cart empty");
            return;
        }

        int total = 0;

        for (CartItem c : cart)
            total += c.price * c.quantity;

        Order order = new Order(new Date().toString(), total, new ArrayList<>(cart));

        orderQueue.add(order);

        cart.clear();
        cartStack.clear();

        System.out.println("Order placed successfully! Total Rs." + total);
    }

    static void processOrders() {

        if (orderQueue.isEmpty()) {
            System.out.println("No orders");
            return;
        }

        while (!orderQueue.isEmpty()) {

            Order o = orderQueue.poll();

            System.out.println("\nProcessing Order");
            System.out.println("Date: " + o.date);
            System.out.println("Amount: Rs." + o.amount);

            for (CartItem c : o.items)
                System.out.println(c.name + " x" + c.quantity);
        }
    }
}