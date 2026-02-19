package me.tufts.solitaire;

/**
 * 
 *
 */
public class App 
{
    private static GUI gui;
    private static Logger logger;
    private static Messenger messenger;
    public static void main( String[] args )
    {
        // initialize logger and messenger
        logger = Logger.getInstance();
        logger.log("Starting Carter's Solitaire");
        messenger = Messenger.getInstance();
        messenger.announce("Welcome to Carter's Solitaire");
        
        // initialize GUI
        try {
            gui = new GUI();
            logger.log("GUI created successfully");
        } catch (Exception e) {
            logger.log("Error creating GUI: " + e.getMessage());
        } finally {
            logger.log("Displaying GUI");
            gui.setVisible(true);
        }

        
    }
}
