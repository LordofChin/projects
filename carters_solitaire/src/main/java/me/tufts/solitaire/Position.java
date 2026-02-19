package me.tufts.solitaire;

public class Position {
    static int x,y,z;

    public Position() 
    {
        x = 100;
        y = 100;
        z = 100;
    }
    public Position(int newx, int newy, int newz) 
    {
        x = newx;
        y = newy;
        z = newz;
    }
    public static void moveTo(int newx, int newy, int newz)
    {
        x = newx;
        y = newy;
        z = newz;
    }
    public static void move(int xOffset, int yOffset, int zOffset)
    {
        x += xOffset;
        y += yOffset;
        z += zOffset;
    }
    public static void shiftTo(int newx,int newy) 
    {
        x = newx;
        y = newy;
    }
    public static void shift(int xOffset, int yOffset) 
    {
        x += xOffset;
        y += yOffset;
    }

    @Override
    public String toString() {
        return String.format("Position{ %d, %d, %d }", x, y, z);
    }
}