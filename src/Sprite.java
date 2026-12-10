/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */

//I dont understand why we put an string in ALL_SPRITES[][]. I have no idea if we should assign each sprite an index in this 2d matrix and there's no comment
//I also don't know what height and width are supposed to be. Should get height and width calculate height and width of the ASCII multiline string or is it something we just assign?
//What is the point of toString() when ASCII art already in string?
//Also there are no comments that show how image should be rendered, and I have no idea what "pause()" means for animateHit
//The instructions are vague and should be clarified on what exactly should be added and what the "best class" is when I am not even sure what is wanted here and what is put in other places. I can't confirm I have fully completed the rubrik if I don't know what is supposed to be coded and how. 
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
    //im assuming that offSetX and offSetY are the offsets from one the top left corner
    private String[] art;//fields
    private int height;
    private int width;
    private int offsetX;
    private int offsetY;

    public String[] getArt() {//get
        return this.art;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int getOffsetX() {
        return this.offsetX;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public Sprite(String[] art, int height, int width, int offsetX, int offsetY) {//sprite
        check(art, height, width, offsetX, offsetY);
        this.art = art;
        this.height = height;
        this.width = width;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    private void check(String[] art, int height, int width, int offsetX, int offsetY) {//error
        if (art == null || art.length == 0) {
            throw new IllegalArgumentException("Sprite art is null or empty");
        }
        if (height <= 0 || width <= 0) {
            throw new IllegalArgumentException("Sprite height and width must be positive");
        }
        if (offsetX < 0 || offsetY < 0) {
            throw new IllegalArgumentException("Sprite offsets cannot be negative");
        }
    }

public void animateHit() {//shake
    int storedOffsetX = this.offsetX; // Store the original x position for animation
    try {
        for (int i = 0; i < 3; i++) {
            this.offsetX = storedOffsetX + 2;
            Thread.sleep(100);
            this.offsetX = storedOffsetX;  
            Thread.sleep(100);
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    } finally {
        this.offsetX = storedOffsetX;         // Always restore exact corner X
    }
}


}