public class Treat 
{
    Cup cup;
    String toppings;
    String flavor;

    public Treat(Cup c, String f, String t){
        cup = c; 
        flavor = f; 
        toppings = t; 
    }

    public Treat(){
        Cup c = new Cup();
        cup = c; 
        toppings = ""; 
        //String f = new Flavor();
        flavor = ""; 
    }

    public String getCup()
    {
        return cup.toString();
    }

    public void setCup(int i)
    {
        Cup newCup = new Cup(i);
        cup = newCup;
    }

    public String getToppings()
    {
        return toppings;
    }

    public void setToppings(String t)
    {
        toppings = t;
    }

    public String getFlavor()
    {
        return flavor.toString();
    }

    public void setFlavor(String f) 
    {
    flavor = f;
    }


    public String toStringone(){ // used in GUI; needed for it to display 2 lines
        return this.getCup() + "  " + this. getFlavor (); 
    }
    
    public String toStringtwo(){ // used in GUI
        return " with " + toppings; 
    }

    public static void main(String[] args) 
    {
        Cup x = new Cup(4);
        ToppingsBar z = new ToppingsBar();
        //Treat abc = new Treat(x, y, z.randomTopping());
      //  System.out.println(abc.getFlavor());
     //   System.out.println(abc.toString());
    }
}