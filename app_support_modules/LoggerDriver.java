

public class LoggerDriver {
	public static void main(String [] args) {
		Logger logger = Logger.getInstance();
		logger.log("Application Started");
		logger.log("Operations Performed");
		logger.log("Operation Closing");
    }
}
