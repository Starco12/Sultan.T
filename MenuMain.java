package menuItem;

public class MenuMain {
    static void main(String[] args) {
        MenuItem coffee = new Coffe("Espresso",50);
        MenuItem snack = new Snack("Croissant",250);
        coffee.serve();
        snack.serve();

        MenuItem.PriceInfo price1 = coffee.new PriceInfo();
        MenuItem.PriceInfo price2 = snack.new PriceInfo();
        price1.showPrice();
        price2.showPrice();

        int total = coffee.getPrice() + snack.getPrice();
        System.out.println("Total: "+ total);









    }

}
