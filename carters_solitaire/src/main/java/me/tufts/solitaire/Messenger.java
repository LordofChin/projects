package me.tufts.solitaire;

public class Messenger {
    private static Messenger messenger;
    public Messenger(){}
    public static Messenger getInstance()
    {
        if (messenger == null)
        {
            messenger = new Messenger();    
        }
        return messenger;
    }
    public void announce(String message)
    {
        StringBuilder wrapper = new StringBuilder();
        for (int i = 0; i < message.length() + 12; i++)
        {
            wrapper.append("=");
        }
        System.out.println(wrapper.toString());
        System.out.println("||    " + message + "    ||");
        System.out.println(wrapper.toString());
    }
}