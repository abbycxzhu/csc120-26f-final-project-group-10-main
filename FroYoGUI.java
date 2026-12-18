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
    private Worker player;

    public FroYoGUI()
    { // constructor (where everything happens)
        FroYoShop shop = new FroYoShop(); // new froyoshop for accessing methods
        player = new Worker();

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
            
            background[0] = new ImageIcon("Instructions page.png").getImage(); // Instructions 
            
            backgroundPanel.repaint();

            backgroundPanel.remove(startButton); // removed start button

            JButton instructionButton = new JButton(); // added next button on instructions page
            instructionButton.setBounds(614, 629, 165, 143);
            instructionButton.setOpaque(false);
            instructionButton.setContentAreaFilled(false);
            instructionButton.setBorderPainted(false);
            instructionButton.setFocusPainted(false);

            backgroundPanel.add(instructionButton);

            backgroundPanel.revalidate();

            instructionButton.addActionListener(e2 -> 
            { // check its working
                System.out.println("Welcome to your first day on the job at the fro-yo shop! \n" + //
                                "Every day, customers will come in with orders. They might be angry, new, or regulars. (They'll let you known which they are.) \n" + //
                                "They'll choose a cup size, an order flavor, and a topping. \n" + //
                                "Depending on the type of customer, their order will disappear after some number of seconds, so make sure to remember it!");
            
            Customer customer = shop.getCustomer(); // we need info abt customer for everything that happens below
            String png = shop.getpng(); // figure out which image we need
            background[0] = new ImageIcon(png).getImage(); // set background to new customer
            
            backgroundPanel.repaint();

            backgroundPanel.remove(instructionButton); // remove instruction button bc were on new page

            // label with name and chance of returning of customer
            JLabel name = new JLabel("<html> Name: " + customer.getname() + "<br> Chance of Return: " + customer.getcomingbackmod() + "%<html>");
            name.setBounds(40, 50, 280, 100);
            name.setFont(new Font("Georgia", Font.BOLD, 20));
            name.setOpaque(false);
            name.setBackground(null);
            name.setForeground(Color.WHITE);
            backgroundPanel.add(name);
            
            // label with customer order
            JLabel order = new JLabel("<html> Order: " + shop.customerOrder.toStringone() + "<br> " + shop.customerOrder.toStringtwo() + "<html>");
            order.setBounds(60, 200, 200, 100);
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

        
            sizeButton.addActionListener(e4 -> 
            {
            JLabel sizeQ = new JLabel("<html> How many ounces does the customer want? <html>");
            sizeQ.setBounds(275, 50, 280, 100);
            sizeQ.setFont(new Font("Georgia", Font.BOLD, 25));
            sizeQ.setOpaque(false);
            sizeQ.setBackground(null);
            sizeQ.setForeground(Color.WHITE);
            backgroundPanel.add(sizeQ);

            backgroundPanel.remove(name);  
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

        });
            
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

    public void flavor()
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

    public void toppings()
    {
        System.out.println("toppings yay!!");
        backgroundPanel.remove(vanilla);
        backgroundPanel.remove(chocolate);
        backgroundPanel.remove(strawberry);
        backgroundPanel.remove(blueberry);
        backgroundPanel.remove(peppermint);
        backgroundPanel.remove(cookies);

        
        backgroundPanel.revalidate();
        backgroundPanel.repaint();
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
