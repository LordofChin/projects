package me.tufts.solitaire;

import java.io.Serializable;

public class Settings implements Serializable
{
    private static Settings settings;
    private boolean timestampedLogs = true;
    private final String LOG_PATH = "logs/";
    private final String SAVE_PATH = "saves/";
    
    public Settings() {}
    public static Settings getInstance()
    {
        if (settings == null)
        {
            settings = new Settings();
        }
        return settings;
    }
    public boolean isTimestampedLogs() {
        return timestampedLogs;
    }
    public void setTimestampedLogs(boolean timestampedLogs) {
        this.timestampedLogs = timestampedLogs;
    }
    public String getLogPath() {
        return LOG_PATH;
    }
    public String getSavePath() {
        return SAVE_PATH;
    }

    public boolean writeToFile() {
        return LOG_PATH != null && !LOG_PATH.isEmpty();
    }
    public boolean readFromFile() {
        return LOG_PATH != null && !LOG_PATH.isEmpty();
    }
}
