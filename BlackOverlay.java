import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class BlackOverlay here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */ 
// BlackOverlay.java

public class BlackOverlay extends Actor {
    private enum State { IDLE, FADING_IN, FADING_OUT }
    private State state = State.IDLE;

    private int speed = 50; // pixels per frame

    public BlackOverlay(int width, int height) {
        GreenfootImage img = new GreenfootImage(width, height);
        img.setColor(Color.BLACK);
        img.fillRect(0, 0, width, height);
        setImage(img);
    }

    public void addedToWorld(World world) {
        // start fully off-screen to the left so it’s not visible
        setLocation(-getImage().getWidth(), world.getHeight()/2); // -650, 350 for 1300x700
    }

    public void act() {
        if (state == State.FADING_IN) {
            // slide right until centered (fully covering)
            setLocation(getX() + speed, getY());
            if (getX() >= getWorld().getWidth()/2) { // reached center (650)
                state = State.IDLE;
            }
        } else if (state == State.FADING_OUT) {
            // slide right until completely off-screen, then reset off-screen left for reuse
            setLocation(getX() + speed, getY());
            int rightEdge = getX() + getImage().getWidth()/2;
            if (rightEdge > getWorld().getWidth()) {
                state = State.IDLE;
                // reset position off-screen left for the next fade-in
                setLocation(-getImage().getWidth()/2, getY());
            }
        }
    }

    // Call to start sliding in (fade into black)
    public void startFadeIn() {
        // ensure we begin off-screen left
        setLocation(-getImage().getWidth()/2, getY());
        state = State.FADING_IN;
    }

    // Call to start sliding out (reveal world)
    public void startFadeOut() {
        // ensure we begin fully covering the world
        setLocation(getWorld().getWidth()/2, getWorld().getHeight()/2);
        state = State.FADING_OUT;
    }

    // Optional: adjust speed dynamically
    public void setSpeed(int pixelsPerFrame) {
        speed = Math.max(1, pixelsPerFrame);
    }
}
