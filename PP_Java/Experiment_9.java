interface Drawable {
    void draw();
}

class Rectangle implements Drawable {
    public void draw() {
        System.out.println("drawing rectangle");

    }
}

class Circle implements Drawable {
    public void draw() {
        System.out.println("drawing circle");
    }
}

public class Experiment_9 {
    public static void main(String args[]) {
        Drawable b = new Rectangle();
        b.draw();
        Drawable d = new Circle();
        d.draw();
    }
}
