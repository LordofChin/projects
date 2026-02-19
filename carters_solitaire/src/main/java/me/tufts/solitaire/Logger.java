package me.tufts.solitaire;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

final class Logger
{
	private static Logger logger;
	private FileWriter writer;
	private String timestamp;
	private final String path = "carters_solitaire/logs/";
	private static boolean timestamped = false;
	private FileWriter errorWriter;

	public Logger()
	{
		LocalDateTime now = LocalDateTime.now();
		this.timestamp = now.format(DateTimeFormatter.ofPattern("MM-dd-yyyy@HH:mm:ss"));
		try{
			writer = new FileWriter(path + ((timestamped) ? this.timestamp + "-": "") + "app.log", true);
		} catch(IOException e) {
			log("Error initializing logger: " + e.getMessage());
		} finally {
			log("Logger initialized successfully");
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
	public static Logger getInstance(boolean timestamped)
	{
		Logger.timestamped = timestamped;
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
			String log = new Log(message).toString();
			System.out.print(log);
			writer.write(log);
			writer.flush();
		}
		catch(IOException e)
		{
			System.err.println("Error writing to log file: " + e.getMessage());
		}
	}
	public void report(String errorMessage) 
	{
		if (errorWriter	== null) 
			{
				try {
					errorWriter = new FileWriter(path + timestamp + "-errors.log", true);
				} catch (IOException e) {
					logger.log("Error Logger failed to be initialized: " + e.getMessage());
				}
			}
		try{
			String error = new Error(errorMessage).toString();
			System.out.print(error);
			errorWriter.write(error);
			writer.write(error);
			errorWriter.flush();
			writer.flush();
		} catch(IOException e) {
			logger.log("Error writing to error log file: " + e.getMessage());
		}
	}
}

class Log
{
	private final String timestamp;
	private final String message;
	public Log(String message)
	{
		LocalDateTime now = LocalDateTime.now();
		this.timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
		this.message = message;
	}
	@Override
	public String toString()
	{
		return timestamp + " - " + message + "\n";
	}
}

class Error extends Log
{
	public Error(String message)
	{
		super(message);
	}
	@Override
	public String toString()
	{
		return "ERROR: " + super.toString();
	}
}