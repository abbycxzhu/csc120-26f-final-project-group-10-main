import java.util.ArrayList;

public class ToppingsBar { // all set; no changes needed
    public int stock;
    ArrayList<String> toppings; 

    public ToppingsBar ()
    {
        stock = 15;
        toppings = new ArrayList<String>();
        toppings.add("Strawberries");
        toppings.add("Mango");
        toppings.add("Raspberries");
        toppings.add("Blueberries");
        toppings.add("Sprinkles");
        toppings.add("Chocolate Chips");
        toppings.add("Mochi");
        toppings.add("Shredded Coconut");
        toppings.add("Walnuts");
        toppings.add("M&Ms");
        toppings.add("Jungle Sauce");
        toppings.add("Caramel Drizzle");
        toppings.add("Peanut Butter Drizzle");
        toppings.add("Oreos");
    }

    public String randomTopping()
    {
        int randomNum = (int)(Math.random()*toppings.size());
        this.stock--;
        return toppings.get(randomNum);
    }

    public String getTopping(int index){
        return toppings.get(index);
    }

    public String getTopping(String topping){
        return topping;
    }
    public static void main (String[]args){
        ToppingsBar test = new ToppingsBar();
        System.out.println(test.randomTopping());
        System.out.println(test.stock);
        System.out.println(test.randomTopping());
        System.out.println(test.stock);
        System.out.println(test.toppings.get(0));
    }
}
