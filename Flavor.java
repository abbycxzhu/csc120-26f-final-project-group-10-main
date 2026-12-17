import java.util.ArrayList;

public class Flavor // leave alone; all set
{
        
    public String flavorf;

    public Flavor(String f)
    {
        flavorf = f;
    }
        
    public void setRandom(){
        ArrayList<String> options = new ArrayList<>();
        options.add("Vanilla");         
        options.add("Strawberry");
        options.add("Chocolate");
        options.add("Blueberry");
        options.add("Peppermint Holiday Special");
        options.add("Cookies and Cream");
        int randomNum = (int)(Math.random()* (options.size()));
        this.flavorf = options.get(randomNum);
     }

    public Flavor()
    {
        flavorf = "Vanilla";
    }
      
    public String toString()
    {
        return flavorf + " Flavor";
    }

    public static void main (String[]args){
        Flavor testFlavor = new Flavor("Vanilla");
        System.out.println(testFlavor.flavorf);
        testFlavor.setRandom();
        System.out.println(testFlavor.flavorf);
        testFlavor.setRandom();
        System.out.println(testFlavor.flavorf);
        testFlavor.setRandom();
        System.out.println(testFlavor.flavorf);
        testFlavor.setRandom();
        System.out.println(testFlavor.flavorf);

    }
}


