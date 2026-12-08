public class Main {
    public static void main(String[] args) {
        CoffeeShop shop = new CoffeeShop();

        Coffee coffee = new Coffee(
                "Капучино", 250, "Средняя", Size.MEDIUM);

        Tea tea = new Tea(
                "Зелёный чай", 150, "Зелёный", Size.LARGE);

        Pastry pastry = new Pastry(
                "Круассан", 180, "Шоколад");

        shop.addMenuItem(coffee);
        shop.addMenuItem(tea);
        shop.addMenuItem(pastry);

        shop.showMenu();

        shop.placeOrder(coffee, pastry);
        shop.placeOrder(tea);

        shop.getStats().showStats();
    }
}