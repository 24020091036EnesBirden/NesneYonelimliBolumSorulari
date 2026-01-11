package tr.edu.istiklal;

public class Circle {
    private double yaricap;

    public Circle(double yaricap){
        this.yaricap=yaricap;
    }
    public double getArea(){
        return Math.PI*(yaricap*yaricap);
    }
    public double getPerimeter(){
        return 2*yaricap*Math.PI;
    }

    @Override
    public String toString() {
        return "Daire için"+yaricap+"alan="+getArea()+"cevre"+getPerimeter();
    }
}
