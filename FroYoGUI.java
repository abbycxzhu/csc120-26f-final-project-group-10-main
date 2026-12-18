import javax.swing.*;
import java.awt.*; 

public class FroYoGUI {
    public FroYoGUI(){ // constructor (where everything happens)
        FroYoShop shop = new FroYoShop(); // new froyoshop for accessing methods
        Worker player = new Worker();

        JFrame window = new JFrame(); // making window
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // closes it when you X the window

        Image[] background = {
            new ImageIcon("Opening Page.png").getImage()
         }; // first background of window (intro page)
        
        JPanel backgroundPanel = new JPanel(){
            @Override
            protected void paintComponent(Graphics g){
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
        startButton.addActionListener(e -> {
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

            instructionButton.addActionListener(e2 -> { // check its working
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
            JLabel order = new JLabel("<html>" + shop.customerOrder.toStringone() + "<br> " + shop.customerOrder.toStringtwo() + "<html>");
            order.setBounds(60, 130, 200, 100);
            order.setFont(new Font("Georgia", Font.BOLD, 20));
            order.setOpaque(true);
            order.setBackground(Color.WHITE);
            order.setForeground(new Color(203, 130, 143));
            backgroundPanel.add(order);

            // displayed for a certain amt of seconds based on customer type
            Timer disappearTimer = new Timer(customer.gettimelimit(), e3 -> {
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

            sizeButton.addActionListener(e4 -> {          
            backgroundPanel.remove(name);  
            background[0] = new ImageIcon("Froyo Size.png").getImage(); 
            
            backgroundPanel.repaint();
            backgroundPanel.remove(sizeButton);
            backgroundPanel.remove(start);
            
            backgroundPanel.add(sizeButtonMaker("4", 207, 300));
            backgroundPanel.add(sizeButtonMaker("8", 505, 300));
            backgroundPanel.add(sizeButtonMaker("12", 207, 600));
            backgroundPanel.add(sizeButtonMaker("16", 500, 600));
            backgroundPanel.revalidate();


            player.chooseCup();});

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

    private JButton sizeButtonMaker(String oz, int x, int y)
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
public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FroYoGUI());

    }
}
