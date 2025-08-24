import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class home here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class home extends World
{
    private GreenfootSound backgroundMusic;
    

    /**
     * Constructor for objects of class home.
     * 
     */
    public home()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 600, 1); 
        backgroundMusic = new GreenfootSound("backsoundhome.mp3");  // Ganti dengan nama file musik Anda
        backgroundMusic.playLoop();  // Play the music in a loop
        prepare();
    }
    public void act() {
        if (Greenfoot.isKeyDown("enter")) {
            backgroundMusic.stop();
            Greenfoot.setWorld(new MyWorld());
        }
    }
    public void started() {
        backgroundMusic.playLoop();  // Play music when the world starts
    }

    public void stopped() {
        backgroundMusic.pause();  // Pause music when the world play
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {

        play play = new play();
        addObject(play,495,377);
        play.setLocation(530,404);
        play.setLocation(735,408);
        play.setLocation(501,466);
        play.setLocation(537,511);
        play.setLocation(532,518);
        play.setLocation(526,498);
        play.setLocation(496,512);
        play.setLocation(496,562);
        play.setLocation(568,557);
        play.setLocation(548,568);
        play.setLocation(524,540);
    }

    



}
