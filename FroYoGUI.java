import javax.swing.*;
import java.awt.*; 

public class FroYoGUI 
{
    private JPanel backgroundPanel;
    private Image[] background;
    private JButton four;
    private JButton eight;
    private JButton twelve;
    private JButton sixteen;
    private JButton vanilla;
    private JButton chocolate;
    private JButton strawberry;
    private JButton blueberry;
    private JButton peppermint;
    private JButton cookies;
    private JLabel flavorQ;
    private JLabel toppingsQ;
    private Worker player;
    private JButton strawberries;
    private JButton mango;
    private JButton raspberries;
    private JButton blueberries;
    private JButton sprinkles;
    private JButton chocolateChips;
    private JButton mochi;
    private JButton shreddedCoconut;
    private JButton walnuts;
    private JButton MnMs;
    private JButton jungleSauce;
    private JButton caramelDrizzle;
    private JButton peanutButterDrizzle;
    private JButton oreos;
    private JLabel orderUp;
    private FroYoShop shop;
    private JLabel playerOrder;
    private Customer customer;
    private JLabel money;
    private JButton instructionButton;
    private JLabel success;
    private JLabel fail;

    public FroYoGUI()
    { // constructor (where everything happens)
        shop = new FroYoShop(); // new froyoshop for accessing methods
        player = new Worker();

        money = new JLabel("<html> $: " + player.money + " <html>", SwingConstants.CENTER);
        money.setBounds(700, 20, 60, 40);
        money.setFont(new Font("Georgia", Font.BOLD, 20));
        money.setOpaque(true);
        money.setBackground(new Color(203, 130, 143));
        money.setForeground(Color.WHITE);


        JFrame window = new JFrame(); // making window
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // closes it when you X the window

        background = new Image[]
        {
            new ImageIcon("Opening Page.png").getImage()
        }; // first background of window (intro page)
        
        backgroundPanel = new JPanel()
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                g.drawImage(background[0], 0, 0, 800, 800, this); 
                // drawing background by painting
            }     
        };
       
        backgroundPanel.setLayout(null); 
        backgroundPanel.setPreferredSize(new Dimension(800, 800)); // resizing

        // Invisible button to start game overlayed on top of our canva button
        JButton startButton = new JButton(); 
        startButton.setBounds(614, 629, 165, 143);
        startButton.setOpaque(false);
        startButton.setContentAreaFilled(false);
        startButton.setBorderPainted(false);
        startButton.setFocusPainted(false);

        // Intro page transitions to instruction page
        startButton.addActionListener(e -> 
        {
            System.out.println("Game starting...");
            System.out.println("Welcome to your first day on the job at the fro-yo shop! \n" + //
                                "Every day, customers will come in with orders. They might be angry, new, or regulars. (They'll let you known which they are.) \n" + //
                                "They'll choose a cup size, an order flavor, and a topping. \n" + //
                                "Depending on the type of customer, their order will disappear after some number of seconds, so make sure to remember it!");
            
            background[0] = new ImageIcon("Instructions page.png").getImage(); // Instructions 
            
            backgroundPanel.repaint();

            backgroundPanel.remove(startButton); // removed start button

            instructionButton = new JButton(""); // added next button on instructions page
            instructionButton.setBounds(614, 629, 165, 143);
            instructionButton.setOpaque(false);
            instructionButton.setBorderPainted(false);

            backgroundPanel.add(instructionButton);

            backgroundPanel.revalidate();

            instructionButton.addActionListener(e2 -> 
            {instruction();});
            
    });

        backgroundPanel.add(startButton); // add button

        // various features related to the window
        window.setContentPane(backgroundPanel);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("FroYo Fest");

        window.pack(); 
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    public void instruction()
    {
            customer = shop.getCustomer(); // we need info abt customer for everything that happens below
            String png = shop.getpng(); // figure out which image we need
            background[0] = new ImageIcon(png).getImage(); // set background to new customer
            backgroundPanel.add(money);

            backgroundPanel.repaint();

            backgroundPanel.remove(instructionButton); // remove instruction button bc were on new page
            //backgroundPanel.remove(playerOrder);
            //backgroundPanel.remove(orderUp);

            // label with name and chance of returning of customer
            JLabel name = new JLabel("<html> Name: " + customer.getName() + "<br> Chance of Return: " + customer.getcomingbackmod() + "%<html>");
            name.setBounds(40, 50, 280, 100);
            name.setFont(new Font("Georgia", Font.BOLD, 20));
            name.setOpaque(false);
            name.setBackground(null);
            name.setForeground(Color.WHITE);
            backgroundPanel.add(name);
            
            // label with customer order
            JLabel order = new JLabel("<html> Order: " + shop.customerOrder.toStringone() + "<br> " + shop.customerOrder.toStringtwo() + "<html>");
            order.setBounds(60, 200, 400, 100);
            order.setFont(new Font("Georgia", Font.BOLD, 20));
            order.setOpaque(true);
            order.setBackground(new Color(203, 130, 143));
            order.setForeground(Color.WHITE);
            backgroundPanel.add(order);

            // displayed for a certain amt of seconds based on customer type
            Timer disappearTimer = new Timer(customer.gettimelimit(), e3 -> 
            {
                order.setVisible(false);
            }); 
            JLabel start = new JLabel("<html> START <html>");
            start.setBounds(650, 650, 280, 100);
            start.setFont(new Font("Georgia", Font.BOLD, 25));
            start.setOpaque(false);
            start.setBackground(null);
            start.setForeground(Color.WHITE);
            backgroundPanel.add(start);

            disappearTimer.start(); 

            JButton sizeButton = new JButton();
            sizeButton.setBounds(614, 629, 165, 143);
            sizeButton.setOpaque(true);
            sizeButton.setContentAreaFilled(true);
            sizeButton.setBorderPainted(false);
            sizeButton.setFocusPainted(true);
            sizeButton.setBackground(new Color(203, 130, 143));

            backgroundPanel.add(sizeButton);
            backgroundPanel.revalidate();

        
            sizeButton.addActionListener(e4 -> //asks player to choose size
            {
            JLabel sizeQ = new JLabel("<html> How many ounces does the customer want? <html>");
            sizeQ.setBounds(275, 50, 280, 100);
            sizeQ.setFont(new Font("Georgia", Font.BOLD, 25));
            sizeQ.setOpaque(false);
            sizeQ.setBackground(null);
            sizeQ.setForeground(Color.WHITE);
            backgroundPanel.add(sizeQ);

            backgroundPanel.remove(name);
            backgroundPanel.remove(order);  
            background[0] = new ImageIcon("Froyo Size.png").getImage(); 
            
            backgroundPanel.repaint();
            backgroundPanel.remove(sizeButton);
            backgroundPanel.remove(start);
            four = sizeButtonMaker(4, 207, 300);
            eight = sizeButtonMaker(8, 505, 300);
            twelve = sizeButtonMaker(12, 207, 600);
            sixteen = sizeButtonMaker(16, 500, 600);

            backgroundPanel.add(four);
            backgroundPanel.add(eight);
            backgroundPanel.add(twelve);
            backgroundPanel.add(sixteen);
            backgroundPanel.revalidate();
            four.addActionListener(e5 -> {
            player.chooseCup(4); 
            flavor();
            backgroundPanel.remove(sizeQ);
            });
            eight.addActionListener(e6 -> {
            player.chooseCup(8);
            flavor();
            backgroundPanel.remove(sizeQ);
            });
            twelve.addActionListener(e7 -> {
            player.chooseCup(12); 
            flavor();
            backgroundPanel.remove(sizeQ);
            });
            sixteen.addActionListener(e8 -> {
            player.chooseCup(16);
            flavor();
            backgroundPanel.remove(sizeQ);
            });
            });
    }

    public void flavor() //asks player to choose flavor
    {
        backgroundPanel.remove(four);
        backgroundPanel.remove(eight);
        backgroundPanel.remove(twelve);
        backgroundPanel.remove(sixteen);        
        background[0] = new ImageIcon("Flavor.png").getImage(); 
        backgroundPanel.revalidate();
        backgroundPanel.repaint();

        flavorQ = new JLabel("<html> Which flavor does the customer want? <html>");
        flavorQ.setBounds(275, 50, 280, 100);
        flavorQ.setFont(new Font("Georgia", Font.BOLD, 25));
        flavorQ.setOpaque(false);
        flavorQ.setBackground(null);
        flavorQ.setForeground(Color.WHITE);
        backgroundPanel.add(flavorQ);
        
        vanilla = new JButton("<html> Vanilla <html>");
        vanilla.setFont(new Font("Georgia", Font.BOLD, 25));
        vanilla.setForeground(Color.WHITE);
        vanilla.setBounds(75, 200, 175, 40);
        vanilla.setOpaque(true);
        vanilla.setBorderPainted(false);
        vanilla.setBackground(new Color(203, 130, 143));
        backgroundPanel.add(vanilla);

        chocolate = new JButton("<html> Chocolate <html>");
        chocolate.setFont(new Font("Georgia", Font.BOLD, 25));
        chocolate.setForeground(new Color(123, 63, 0));
        chocolate.setBounds(75, 265, 175, 40);
        chocolate.setOpaque(true);
        chocolate.setBorderPainted(false);
        chocolate.setBackground(new Color(203, 130, 143));
        backgroundPanel.add(chocolate);


        strawberry = new JButton("<html> Strawberry <html>");
        strawberry.setFont(new Font("Georgia", Font.BOLD, 25));
        strawberry.setForeground(Color.PINK);
        strawberry.setBounds(75, 330, 175, 40);
        strawberry.setOpaque(true);
        strawberry.setBorderPainted(false);
        strawberry.setBackground(new Color(203, 130, 143));
        backgroundPanel.add(strawberry);

        blueberry = new JButton("<html> Blueberry <html>");
        blueberry.setFont(new Font("Georgia", Font.BOLD, 25));
        blueberry.setForeground(Color.BLUE);
        blueberry.setBounds(375, 200, 175, 40);
        blueberry.setOpaque(true);
        blueberry.setBorderPainted(false);
        blueberry.setBackground(new Color(203, 130, 143));
        backgroundPanel.add(blueberry);

        peppermint = new JButton("<html> Peppermint Holiday Special <html>");
        peppermint.setFont(new Font("Georgia", Font.BOLD, 25));
        peppermint.setForeground(Color.RED);
        peppermint.setBounds(375, 265, 410, 40);
        peppermint.setOpaque(true);
        peppermint.setBorderPainted(false);
        peppermint.setBackground(new Color(203, 130, 143));
        backgroundPanel.add(peppermint);

        cookies = new JButton("<html> Cookies and Cream <html>");
        cookies.setFont(new Font("Georgia", Font.BOLD, 25));
        cookies.setForeground(Color.BLACK);
        cookies.setBounds(375, 330, 300, 40);
        cookies.setOpaque(true);
        cookies.setBorderPainted(false);
        cookies.setBackground(new Color(203, 130, 143));
        backgroundPanel.add(cookies);
        
        backgroundPanel.revalidate();
        backgroundPanel.repaint();

        vanilla.addActionListener(e9 -> {
        player.chooseFlavor("Vanilla");
        toppings();
        });
        chocolate.addActionListener(e10 -> {
        player.chooseFlavor("Chocolate");
        toppings();
        });
        strawberry.addActionListener(e11 -> {
        player.chooseFlavor("Strawberry");
        toppings();
        });
        blueberry.addActionListener(e12 -> {
        player.chooseFlavor("Blueberry");
        toppings();
        });
        peppermint.addActionListener(e13 -> {
        player.chooseFlavor("Peppermint Holiday Special");
        toppings();
        });
        cookies.addActionListener(e14 -> {
        player.chooseFlavor("Cookies and Cream");
        toppings();
        });
    }

    public void toppings() //asks player to choose topping
    {
        backgroundPanel.remove(vanilla);
        backgroundPanel.remove(chocolate);
        backgroundPanel.remove(strawberry);
        backgroundPanel.remove(blueberry);
        backgroundPanel.remove(peppermint);
        backgroundPanel.remove(cookies);
        backgroundPanel.remove(flavorQ);
        
        toppingsQ = new JLabel("<html> Which topping does the customer want? <html>");
        toppingsQ.setBounds(275, 50, 280, 100);
        toppingsQ.setFont(new Font("Georgia", Font.BOLD, 25));
        toppingsQ.setOpaque(false);
        toppingsQ.setBackground(null);
        toppingsQ.setForeground(Color.WHITE);
        backgroundPanel.add(toppingsQ);

        strawberries = toppingsButtonMaker("Strawberries", 60, 200);
        mango = toppingsButtonMaker("Mango", 60, 265);
        raspberries = toppingsButtonMaker("Raspberries", 60, 330);
        blueberries = toppingsButtonMaker("Blueberries", 60, 395);
        sprinkles = toppingsButtonMaker("Sprinkles", 60, 460);
        chocolateChips = toppingsButtonMaker("Chocolate Chips", 60, 525);
        mochi = toppingsButtonMaker("Mochi", 60, 590);
        shreddedCoconut = toppingsButtonMaker("Shredded Coconut", 415, 590);
        walnuts = toppingsButtonMaker("Walnuts", 415, 525);
        MnMs = toppingsButtonMaker("M&Ms", 415, 200);
        jungleSauce = toppingsButtonMaker("Jungle Sauce", 415, 265);
        caramelDrizzle = toppingsButtonMaker("Caramel Sauce", 415, 330);
        peanutButterDrizzle = toppingsButtonMaker("Peanut Butter Drizzle", 415, 395);
        oreos = toppingsButtonMaker("Oreos", 415, 460);

        backgroundPanel.add(strawberries);
        backgroundPanel.add(mango);
        backgroundPanel.add(raspberries);
        backgroundPanel.add(blueberries);
        backgroundPanel.add(sprinkles);
        backgroundPanel.add(chocolateChips);
        backgroundPanel.add(mochi);
        backgroundPanel.add(shreddedCoconut);
        backgroundPanel.add(walnuts);
        backgroundPanel.add(MnMs);
        backgroundPanel.add(jungleSauce);
        backgroundPanel.add(caramelDrizzle);
        backgroundPanel.add(peanutButterDrizzle);
        backgroundPanel.add(oreos);

        backgroundPanel.revalidate();
        backgroundPanel.repaint();

        strawberries.addActionListener(e15 -> {
        player.chooseTopping("Strawberries");
        check();
        });
        mango.addActionListener(e16 -> {
        player.chooseTopping("Mango");
        check();
        });
        raspberries.addActionListener(e17 -> {
        player.chooseTopping("Raspberries");
        check();
        });
        blueberries.addActionListener(e18 -> {
        player.chooseTopping("Blueberries");
        check();
        });
        sprinkles.addActionListener(e19 -> {
        player.chooseTopping("Sprinkles");
        check();
        });
        chocolateChips.addActionListener(e20 -> {
        player.chooseTopping("Chocolate Chips");
        check();
        });
        mochi.addActionListener(e21 -> {
        player.chooseTopping("Mochi");
        check();
        });
        shreddedCoconut.addActionListener(e22 -> {
        player.chooseTopping("Shredded Coconut");
        check();
        });
        walnuts.addActionListener(e23 -> {
        player.chooseTopping("Walnuts");
        check();
        });
        MnMs.addActionListener(e24 -> {
        player.chooseTopping("M&Ms");
        check();
        });
        jungleSauce.addActionListener(e25 -> {
        player.chooseTopping("Jungle Sauce");
        check();
        });
        caramelDrizzle.addActionListener(e26 -> {
        player.chooseTopping("Caramel Drizzle");
        check();
        });
        peanutButterDrizzle.addActionListener(e27 -> {
        player.chooseTopping("Peanut Butter Drizzle");
        check();
        });
        oreos.addActionListener(e28 -> {
        player.chooseTopping("Oreos");
        check();
        });
    }

    public void check() //checks if what player made matches the order
    {
        backgroundPanel.remove(strawberries);
        backgroundPanel.remove(mango);
        backgroundPanel.remove(raspberries);
        backgroundPanel.remove(blueberries);
        backgroundPanel.remove(sprinkles);
        backgroundPanel.remove(chocolateChips);
        backgroundPanel.remove(mochi);
        backgroundPanel.remove(shreddedCoconut);
        backgroundPanel.remove(walnuts);
        backgroundPanel.remove(MnMs);
        backgroundPanel.remove(jungleSauce);
        backgroundPanel.remove(caramelDrizzle);
        backgroundPanel.remove(peanutButterDrizzle);
        backgroundPanel.remove(oreos);
        backgroundPanel.remove(toppingsQ);

        backgroundPanel.revalidate();
        backgroundPanel.repaint();

        orderUp = new JLabel("<html> Order up! <html>");
        orderUp.setBounds(315, 40, 250, 100);
        orderUp.setFont(new Font("Georgia", Font.BOLD, 35));
        orderUp.setOpaque(false);
        orderUp.setBackground(null);
        orderUp.setForeground(Color.WHITE);
        backgroundPanel.add(orderUp);

        playerOrder = new JLabel("<html> What you made: <br> - " + player.madeOrder.getCup() + "<br>- " + 
                                player.madeOrder.getFlavor() + "<br>- " + player.madeOrder.getToppings() + 
                                "<html>", SwingConstants.CENTER);
        playerOrder.setBounds(60, 200, 300, 200);
        playerOrder.setFont(new Font("Georgia", Font.BOLD, 20));
        playerOrder.setOpaque(true);
        playerOrder.setBackground(new Color(203, 130, 143));
        playerOrder.setForeground(Color.WHITE);
        backgroundPanel.add(playerOrder);

        JLabel customerOrder = new JLabel("<html> What " + customer.getName() + " ordered: <br> - " + 
                                 shop.customerOrder.getCup() + "<br>- " + shop.customerOrder.getFlavor() + 
                                 "<br>- " + shop.customerOrder.getToppings() + 
                                 "<html>", SwingConstants.CENTER);
        customerOrder.setBounds(425, 200, 300, 200);
        customerOrder.setFont(new Font("Georgia", Font.BOLD, 20));
        customerOrder.setOpaque(true);
        customerOrder.setBackground(new Color(203, 130, 143));
        customerOrder.setForeground(Color.WHITE);
        backgroundPanel.add(customerOrder);

        success = new JLabel("<html> You made 5 dollars! Now you have " + player.money + " dollars! <html>", SwingConstants.CENTER);
        success.setBounds(145, 450, 550, 100);
        success.setFont(new Font("Georgia", Font.BOLD, 20));
        success.setOpaque(true);
        success.setBackground(new Color(203, 130, 143));
        success.setForeground(Color.WHITE);

        fail = new JLabel("<html> That's not right...do better next time. <html>", SwingConstants.CENTER);
        fail.setBounds(145, 450, 550, 100);
        fail.setFont(new Font("Georgia", Font.BOLD, 20));
        fail.setOpaque(true);
        fail.setBackground(new Color(203, 130, 143));
        fail.setForeground(Color.WHITE);
        //player.deliverOrder(shop.customerOrder);
        if(player.deliverOrder(shop.customerOrder))
        {
            backgroundPanel.add(success);
        }
        else
        {
            backgroundPanel.add(fail);
        }
        money.setText("<html> $: " + player.money + " <html>");

        JButton newOrder = new JButton("<html> NEXT <html>");
        newOrder.setFont(new Font("Georgia", Font.BOLD, 20));
        newOrder.setBounds(614, 629, 165, 143);
        newOrder.setOpaque(true);
        newOrder.setBorderPainted(false);
        newOrder.setBackground(new Color(203, 130, 143));
        newOrder.setForeground(Color.WHITE);
        backgroundPanel.add(newOrder);
     
        newOrder.addActionListener(e29 -> 
        {
            backgroundPanel.remove(success);
            backgroundPanel.remove(fail);
            backgroundPanel.remove(playerOrder);
            backgroundPanel.remove(newOrder);
            backgroundPanel.remove(customerOrder);
            backgroundPanel.remove(orderUp);
            instruction();
        });

        
        backgroundPanel.revalidate();
        backgroundPanel.repaint();

    }

    private JButton toppingsButtonMaker(String topping, int x, int y)
    {
        JButton t = new JButton("<html>"+ topping + "<html>");
        t.setFont(new Font("Georgia", Font.BOLD, 25));
        t.setForeground(Color.WHITE);
        t.setBounds(x, y, 325, 40);
        t.setOpaque(true);
        t.setBorderPainted(false);
        t.setBackground(new Color(203, 130, 143));
        return t;

    }
    private JButton sizeButtonMaker(int oz, int x, int y)
    {
        JButton b = new JButton("<html>"+ oz + "<html>");
        b.setFont(new Font("Georgia", Font.BOLD, 25));
        b.setForeground(Color.WHITE);
        b.setBounds(x, y, 70, 70);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setBackground(new Color(203, 130, 143));
        return b;

    }
/*
        GamePanel gamePanel = new GamePanel (); 
        window.add(gamePanel);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("FroYo Fest");
        //window.setSize(800,800);
        window.setLayout(new BorderLayout());
        JLabel title = new JLabel(
            "FroYo Fest!",
            SwingConstants.CENTER
        );
        window.add(title, BorderLayout.NORTH);
        JButton button = new JButton("Start Game");
        window.add(button, BorderLayout.CENTER);
        ImageIcon background = new ImageIcon("Opening Page.png");
        Image scaled = background.getImage().getScaledInstance(
            800, 800, Image.SCALE_SMOOTH
        );
        JLabel backgroundLabel = new JLabel(new ImageIcon(scaled));
        window.add(backgroundLabel);
        
        window.pack(); 

        window.setLocationRelativeTo(null);
        window.setVisible(true); 
    }
    
*/
    public static void main(String[] args) 
    {   
        SwingUtilities.invokeLater(() -> new FroYoGUI());
    }
}
