
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;//*******************************************************************************
// Class Definition Section

    public class Monster implements Runnable {

        //Variable Definition Section
        //Declare the variables used in the program
        //You can set their initial values too

        //Sets the width and height of the program window
        final int WIDTH = 1000;
        final int HEIGHT = 700;

        //Declare the variables needed for the graphics
        public JFrame frame;
        public Canvas canvas;
        public JPanel panel;

        public BufferStrategy bufferStrategy;
        public Image JohnPic;
        public Image backgroundPic;
        public Image rayPic;

        //Declare the objects used in the program
        //These are things that are made up of more than one variable type
        public Wrestler John;
        public Wrestler John2;
        public Wrestler John3;
        public int randnumber;
        public Ray ray1;


        // Main method definition
        // This is the code that runs first and automatically
        public static void main(String[] args) {
            Monster ex = new Monster();   //creates a new instance of the game
            new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
        }


        // Constructor Method
        // This has the same name as the class
        // This section is the setup portion of the program
        // Initialize your variables and construct your program objects here.

        public Monster() {

            setUpGraphics();
            randnumber = (int)(Math.random() * 10)+1;
            //variable and objects
            //create (construct) the objects needed for the game and load up
            JohnPic = Toolkit.getDefaultToolkit().getImage("JohnCena.png");
            rayPic = Toolkit.getDefaultToolkit().getImage("RayMysterio.png");//load the picture
            backgroundPic = Toolkit.getDefaultToolkit().getImage("ring.png");
            John = new Wrestler(10,100);
            John2 = new Wrestler(300,10);
            John3 = new Wrestler((int)(Math.random() * 900),(int)(Math.random() * 600));
            System.out.println(John.dx);
            John.dx= 25;
            John2.dy= randnumber;
            John3.dx= randnumber;
            John3.dy= randnumber;
            //	ray1.dy= randnumber;
            ray1 = new Ray((int)(Math.random() * 900),(int)(Math.random() * 600));


            //todo: give astro2 a random number between [1-10]




        }// Monster()


//*******************************************************************************
//User Method Section
//
// put your code to do things here.

        // main thread
        // this is the code that plays the game after you set things up
        public void run() {

            //for the moment we will loop things forever.
            while (true) {

                moveThings();  //move all the game objects
                render();  // paint the graphics
                pause(20); // sleep for 10 ms

            }

        }


        public void moveThings()
        {
            //calls the move( ) code in the objects
            crashing();
            John.move();
            John2.move();
            John3.move();
            ray1.move();
            John.bounce();
            John2.bounce();
            John3.bounce();


        }

        public void crashing(){
            if(John.hitbox.intersects(John2.hitbox)&& John.isCrashing == false){//when they are intersecting
                System.out.println("crash");
                John.dx=-John.dx;
                John2.dx=-John2.dx;
                John.width= John.width + 10;
                John.height=John.height + 10;
                John2.width= John2.width + 10;
                John2.height=John2.height + 10;

                John.isCrashing = true;

            }

            if(!John.hitbox.intersects(John2.hitbox)){//when they are not intersecting
                John.isCrashing = false;
            }

        }

        //Pauses or sleeps the computer for the amount specified in milliseconds
        public void pause(int time ){
            //sleep
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {

            }
        }

        //Graphics setup method
        private void setUpGraphics() {
            frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

            panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
            panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
            panel.setLayout(null);   //set the layout

            // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
            // and trap input events (Mouse and Keyboard events)
            canvas = new Canvas();
            canvas.setBounds(0, 0, WIDTH, HEIGHT);
            canvas.setIgnoreRepaint(true);

            panel.add(canvas);  // adds the canvas to the panel.

            // frame operations
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
            frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
            frame.setResizable(false);   //makes it so the frame cannot be resized
            frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

            // sets up things so the screen displays images nicely.
            canvas.createBufferStrategy(2);
            bufferStrategy = canvas.getBufferStrategy();
            canvas.requestFocus();
            System.out.println("DONE graphic setup");

        }


        //paints things on the screen using bufferStrategy
        private void render() {
            Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
            g.clearRect(0, 0, WIDTH, HEIGHT);
            g.drawImage(backgroundPic, 0, 0, WIDTH, HEIGHT, null);

            //draw the image of the astronaut
            g.drawImage(JohnPic, John.xpos, John.ypos, John.width, John.height, null);
            g.drawImage(JohnPic, John2.xpos, John2.ypos, John2.width, John2.height, null);
            g.drawImage(JohnPic, John3.xpos, John3.ypos, John3.width, John3.height, null);
            g.drawImage(rayPic, ray1.xpos, ray1.ypos, ray1.width, ray1.height, null);


            g.dispose();

            bufferStrategy.show();
        }
    }

