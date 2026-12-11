// Base class with package-private access (or public if moved to its own file)
class Shape {  
    // Overridable method
    void draw() {
        System.out.println("drawing...");
    }  
}  

class Rectangle extends Shape {  
    @Override // Explicitly tells the compiler this overrides Shape's draw()
    void draw() {
        System.out.println("drawing rectangle...");
    }  
}  

class Circle extends Shape {  
    @Override
    void draw() {
        System.out.println("drawing circle...");
    }  
}  

class Triangle extends Shape {  
    @Override
    void draw() {
        System.out.println("drawing triangle...");
    }  
}  

// Main driver class matching your filename
public class Experiment_6 {  
    public static void main(String[] args) {   // Standard array notation string[]
        Shape s;  
        
        s = new Rectangle();  
        s.draw(); // Prints: drawing rectangle... 
        
        s = new Circle();  
        s.draw(); // Prints: drawing circle...
        
        s = new Triangle();  
        s.draw(); // Prints: drawing triangle...
    }  
}
