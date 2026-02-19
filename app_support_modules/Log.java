import java.io.IOException;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Logger
{
	private static Logger logger;
	private FileWriter writer;
	private String timestamp;

	private Logger()
	{
		try
		{
			LocalDateTime now = LocalDateTime.now();
			this.timestamp = now.format(DateTimeFormatter.ofPattern("MM-dd-yyyy@HH:mm:ss"));
			writer = new FileWriter(this.timestamp + ".log", true);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	public static Logger getInstance()
	{
		if (logger == null)
		{
			logger = new Logger();	
		}
		return logger;
	}
	public void log(String message)
	{
		try
		{
			writer.write(new Log(message).toString());
			writer.flush();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
}

public class Log
{
	private String timestamp;
	private String message;
	public Log(String message)
	{
		LocalDateTime now = LocalDateTime.now();
		this.timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));;
		this.message = message;
		System.out.print(this.toString());
	}
	@Override
	public String toString()
	{
		return timestamp + " - " + message + "\n";
	}
}