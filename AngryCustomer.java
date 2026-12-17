import java.util.ArrayList;
import java.util.Random; 

public class AngryCustomer extends Customer 
{   
    public AngryCustomer(){
        super(); // parent class Customer
        comingBack = false; // not in use rn
        timeLimit = 1; // becomes 850 milliseconds in customer.gettimelimit()
        comingbackmod = 1; // percentage of returning (can go up if they they make the order right? eventually incorporate for probability of the customer coming)
        png = "Angry Customer.png"; // used to display the correct customer png in the GUI 
    }

    public String getname(){ // getter for name that appends type (i.e. "Angry Kai")
        Random rand = new Random();
        int randomindex = rand.nextInt(testcustomernames.size());
        name = "Angry " + testcustomernames.get(randomindex);
        return name;
    }
/* 
    public AngryCustomer(String s, boolean c)
    {
        super(s);
        comingBack = c;
    }
*/
   //public void order()
    {

    }

    public void stormOut() // not in use right now
    {
      System.out.println("That's enough!" + name + "has left the shop.");  
    }
}
