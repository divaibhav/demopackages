package packageA;

public class Circle {
    double radius;

    public Circle(){

    }
    public Circle(double radius){
        this.radius = radius;
    }

    public double calculateArea(){
        return Math.PI * Math.pow(radius,2);
    }

    //declare accessor and mutator
    // getter and setter

    public void setRadius(double radius){
        this.radius = radius;
    }
}
