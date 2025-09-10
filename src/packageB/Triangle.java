package packageB;

public class Triangle {
    double base;
    double height;

    public Triangle() {
    }

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }



    public double calculateArea(){
        return (1/2.0) * base * height;
    }
}
