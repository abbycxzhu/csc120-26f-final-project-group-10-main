import java.util.Random;

public class NewCustomer extends Customer { // if any Q's about this, first look at AngryCustomer

    public NewCustomer(){
        super(); 
        comingBack = true;
        timeLimit = 2; 
        comingbackmod = 50;
        png = "New Customer.png";
    }

    public String getname(){
        Random rand = new Random();
        int randomindex = rand.nextInt(testcustomernames.size());
        name = "New " + testcustomernames.get(randomindex);
        return name;
    }
    // public void askQuestion(){

    // }
    
}
