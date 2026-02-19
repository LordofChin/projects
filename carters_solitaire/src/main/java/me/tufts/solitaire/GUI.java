package me.tufts.solitaire;
import javax.swing.JFrame;

/**
 * GUI class for Carter's Solitaire game. This class is responsible for creating the graphical user interface of the game.
 * @param logger - Logger instance to log GUI related events and actions.
 */
class GUI extends JFrame
{
    private static Logger logger;
    public GUI()
    {
        logger = Logger.getInstance();
        logger.log("Creating GUI");
        setTitle("Carter's Solitaire");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

    }
}