package application;

import entities.Circle;
import entities.Rectangle;
import entities.Shape;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Progam {
   static void main(String[] args) {
       List<Shape> shapes = new ArrayList<Shape>();
       shapes.add(new Rectangle(3 , 2));
       shapes.add(new Circle( 2));

       List<Circle> circles = new ArrayList<>();
       circles.add(new Circle(2));
       circles.add(new Circle(3));

       System.out.println("Total area : " + totalArea(circles));
    }
    public static double totalArea(List<? extends Shape> shapes) {
       double sum = 0;
        for (Shape shape : shapes) {
            sum += shape.Area();
        }
        return sum;
    }
}
