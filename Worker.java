import java.util.Scanner;
import javax.swing.*;
import java.awt.*; 

public class Worker {
    public String name; // not used
    public int salary; // not used
    public int strikes; // not used
    public Treat madeOrder = new Treat();

    Scanner myObj = new Scanner(System.in);

    public void takeOrder(){
        //I think we should differentiate between order method and the script of the game
        
        madeOrder = new Treat();
        //this.chooseCup();
        //this.chooseFlavor();
        this.chooseTopping();
    }

    public void restartOrder(){
        //maybe can implement so if at any point player types restart it goes to this method?
        madeOrder = new Treat();
        //this.chooseCup();
        //this.chooseFlavor();
        this.chooseTopping();
    }

    public void chooseCup(int size)
    {
        madeOrder.setCup(size);
    }

    public void chooseFlavor(String flavor)
    {
        //System.out.println("What flavor would the customer like?");
        //String flavor = myObj.nextLine();
        madeOrder.setFlavor(flavor);
    }

    public void chooseTopping(){
        System.out.println("What topping would the customer like?");
        String topping = myObj.nextLine(); 
        ToppingsBar bar = new ToppingsBar();
        madeOrder.toppings = bar.getTopping(topping);
    }

    public void deliverOrder(Treat customerOrder){
        if (customerOrder.toString().equals(madeOrder.toString())) {
            System.out.println("They love it!"); 
        }
        else {
            System.out.println("You made the order wrong. You got a strike.");
            strikes += 1; 
            // customer.comingbackmod -= 1; 
        }
    }
        

    public void takeBreak(){
        
    }


    public static void main(String[] args)
    {
        Worker sophie = new Worker(); 
        sophie.takeOrder(); 
        sophie.chooseCup(4);
        //sophie.chooseFlavor();
        sophie.chooseTopping();
        //sophie.deliverOrder();
    }
}
