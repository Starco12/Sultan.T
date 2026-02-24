package menuItem;

public class Coffe extends MenuItem{
    public  Coffe (String name, int price){
        super(name,price);
    }

    public void serve(){
        System.out.println("Serving Coffee: "+ getName() );
    }


}
