import processing.core.*;

public class App extends PApplet {
    int circleX = 0;
    int circleY = 400;
    int circleSize = 50;

    int scene = 1;

    public static void main(String[] args) {
        PApplet.main("App");
    }

    public void setup() {
        textSize(100);
    }

    public void draw() {
        background(100);
        if (scene == 1) {
            text("Welcome", 300, 200);
        } else if (scene == 2) {
            circleMovement();

        } else if (scene == 3) {
            text("Press r to restart", 300, 200);
        }

    }

    public void circleMovement() {
        circleX += 15;
        if(circleX >=  1600){
            circleX = 0;
        }
        circle(circleX, circleY, circleSize);

    }

    public void keyPressed() {
        if (key == ' ') {
            scene++;
        }

        if (key == 'r') {
            scene = 1;
        }

    }

    public void settings() {
        size(1600, 1200);
    }
}
