import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class FroYoShop
{
    
    int day; 
    Customer currentCustomer;
    Treat customerOrder; 
    Worker player;
    public String png; 

    public FroYoShop(){ // constructor
        day = 1; 
        player = new Worker();
        currentCustomer = generateCustomer(); 
        customerOrder = currentCustomer.order();
    }

    public static void main(String[] args){
        FroYoShop shop = new FroYoShop(); 
        System.out.println(shop.currentCustomer.getName());
        System.out.println(shop.currentCustomer.comingbackmod);
        System.out.println(shop.customerOrder); 

    }
    
    


    public Customer generateCustomer(){ // randomly choose type of customer
        Random random = new Random(); 
        int customerType = random.nextInt(3); 

        if (customerType == 0){
            return new AngryCustomer();
        }

        else if (customerType == 1){
            return new Regular();
        }

        else {
            return new NewCustomer();
        }
    }

    public Customer getCustomer()
    {
        return currentCustomer;
    }

    public String getpng()
    {
        return currentCustomer.png;
    }
}
    /* BELOW NOT NEEDED ANYMORE BC WE'RE USING GRAPHICS 
    ArrayList<Regular> Regulars = new ArrayList<Regular>();
    ToppingsBar toppingsBar = new ToppingsBar();
    public static void main(String[]args){
        Worker player = new Worker();
        System.out.println("Welcome to your first day on the job at the FroYo Shop!");
        pause();
        System.out.println("If you're nervous, don't worry! I'll teach you how to serve customers.");
        pause();
        System.out.println("Every day, customers will come in with orders. Some customers can be angry, regular, or new. They'll let you know which they are.");
        pause();
        System.out.println("They'll choose a cup size, a FroYo flavor, and a topping.");
        pause();
        System.out.println("Their order will disappear after three seconds, so make sure to remember it!");
        pause();
        System.out.println("Ooh, looks like we have our first customer! Let's see what they want.");
        pause();
        pause();
        System.out.println();
        Customer customerOne = new Customer("Tutorial");
        Treat customerOrder = customerOne.order();
        System.out.println("Customer name:" + customerOne.getname() + "\n Chance of returning:" + customerOne.getreturning() + "/100" );
        pause();
        System.out.println("Customer: \"Hello, could I please have a " + customerOrder.toString() + "?\"");
        clearScreen();
        player.takeOrder();
        player.deliverOrder(customerOrder);
        pause();
        System.out.println("Good job! Another happy customer goes out into the world!");
        pause();
        System.out.println("Here's another customer! Let's see what they want!");
        Customer customerTwo = new Customer("Abby");
        Treat customerTwoOrder = customerTwo.order();
        System.out.println("They would like a " + customerTwoOrder.toString());
        player.takeOrder();
        player.deliverOrder(customerTwoOrder);
    }

    public static void clearScreen(){
        try {
        Thread.sleep(3000);
        //System.out.print("\033[H\033[2J");
        //System.out.flush();
        for (int i=0; i<50; i++){
            System.out.println();
        }
        }
        
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    public static void pause(){
        try {
        Thread.sleep(3000);
        //System.out.print("\033[H\033[2J");
        //System.out.flush();
        
        }
        
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
    */