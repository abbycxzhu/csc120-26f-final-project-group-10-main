public class Manager { // not in use rn but would like to use
    public String name; 
    public int satisfaction; 

    public void fireWorker(Worker worker){
        worker.strikes = 3; 
        satisfaction = 0; 
        System.out.println("That's enough! You're fired.");
    }
    public void giveRaise(Worker worker){
        worker.salary += 10; 
    }

    public static void main(String[] args){
        Manager manager = new Manager(); 
        Worker sophie = new Worker(); 
        manager.giveRaise(sophie);
        manager.fireWorker(sophie);
    }
}
