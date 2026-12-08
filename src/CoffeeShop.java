import java.util.ArrayList;

public class CoffeeShop {
    private final ArrayList<MenuItem> menu = new ArrayList<>();
    private final CoffeeShopStats stats = new CoffeeShopStats();

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public void showMenu() {
        System.out.println("--- МЕНЮ ---");

        for (MenuItem item : menu) {
            System.out.println(item.getName()
                    + " — " + item.getPrice() + " руб.");
        }
    }

    public void placeOrder(MenuItem... items) {
        if (items.length == 0) {
            System.out.println("Заказ пуст.");
            return;
        }

        for (MenuItem item : items) {
            if (!menu.contains(item)) {
                System.out.println("Товар отсутствует в меню.");
                return;
            }
        }

        Order order = new Order();

        for (MenuItem item : items) {
            order.addItem(item);
        }

        order.process();
        stats.recordOrder(order.getTotal());
    }

    public CoffeeShopStats getStats() {
        return stats;
    }

    public class Order {
        private final ArrayList<MenuItem> items = new ArrayList<>();

        private void addItem(MenuItem item) {
            items.add(item);
        }

        public double getTotal() {
            double total = 0;

            for (MenuItem item : items) {
                total += item.getPrice();
            }

            return total;
        }

        private void process() {
            System.out.println("\n--- НОВЫЙ ЗАКАЗ ---");

            for (MenuItem item : items) {
                if (item instanceof Preparable) {
                    ((Preparable) item).prepare();
                } else {
                    System.out.println("Добавляем: " + item.getName());
                }
            }

            System.out.println("Итого: " + getTotal() + " руб.");
            System.out.println("Заказ готов!");
        }
    }

    public static class CoffeeShopStats {
        private int totalOrders;
        private double totalRevenue;

        private void recordOrder(double amount) {
            totalOrders++;
            totalRevenue += amount;
        }

        public void showStats() {
            System.out.println("\n--- СТАТИСТИКА ПРОДАЖ ---");
            System.out.println("Количество заказов: " + totalOrders);
            System.out.println("Общая выручка: " + totalRevenue + " руб.");
        }
    }
}