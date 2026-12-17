import java.util.Random;

public class Regular extends Customer { // if any Q's about this, first look at AngryCustomer
    Treat favoriteOrder; // not used rn

    public Regular (){
        super();
        comingBack = true;
        // favoriteOrder = t;
        timeLimit = 3; 
        comingbackmod = 98;
        png = "Regular Customer.png";
    }

    public int tip(){ // not used rn
        return 1;
    }

    public String getname(){
        Random rand = new Random();
        int randomindex = rand.nextInt(testcustomernames.size());
        name = "Regular " + testcustomernames.get(randomindex);
        return name;
    }
}
