public class Cup { // leave alone; all set
    int size;

    public Cup(int s){
        size = s;
    }

    public Cup()
    {
        size = 4;
    }

    public void setRandom()
    {
        int randomNum = (int)(Math.random()*4);
        int[] sizes = {4, 8, 12, 16};
        this.size = sizes[randomNum];
    }

    public String toString()
    {
        String cupstr = size + "oz";
        return cupstr;
    }

    public static void main (String[]args)
    {
        Cup testCup = new Cup(8);
        System.out.println(testCup.size);
        testCup.setRandom();
        System.out.println(testCup.size);
        testCup.setRandom();
        System.out.println(testCup.size);
        testCup.setRandom();
        System.out.println(testCup.size);
        testCup.setRandom();
        System.out.println(testCup.size);

    }
}
