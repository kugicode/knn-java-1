/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package knnexample;
/**
 *
 * @author anzoh
 */
public class KnnExample {

    static class DataPoint{
    double x, y;
    String label;
    
    //parameterized constructor
    DataPoint(double x, double y, String label){
        this.x = x;
        this.y = y;
        this.label = label;
    }
    }
    //Euclidean distance method!
    static double distance(DataPoint p1, DataPoint p2){
        double dx = p1.x - p2.x;
        double dy = p1.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
    // test example
    DataPoint p1 = new DataPoint(2, 2, "A");
    DataPoint p2 = new DataPoint(5, 4, "B");
    double d = distance(p1, p2);
    System.out.println("Distance " + d);

    }
}