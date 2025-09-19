/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package knnexample;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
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
    
         // kNN prediction method
    static String predict(ArrayList<DataPoint> data, DataPoint unknown, int k){
        // Step 1: Compute distances to all points
        ArrayList<DataPoint> sorted = new ArrayList<>(data);
        Collections.sort(sorted, Comparator.comparingDouble(p -> distance(p, unknown)));
        
        // Step 2: Count labels of k nearest neighbors
        HashMap<String, Integer> labelCount = new HashMap<>();
        for(int i = 0; i < k && i< sorted.size(); i++){
        String label = sorted.get(i).label;
        labelCount.put(label, labelCount.getOrDefault(label, 0) +1);
        }
        
        // Step 3: Find label with most votes
        String bestLabel = null;
        int maxCount = -1;
        for(String label : labelCount.keySet()){
        int count = labelCount.get(label);
        if(count > maxCount){
        maxCount = count;
        bestLabel = label;
        }
        }
        return bestLabel;
        
        
    }
    
    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
    // test example
    ArrayList<DataPoint> data = new ArrayList<>();
    
    data.add(new DataPoint(1, 2, "A"));
    data.add(new DataPoint(2, 3, "A"));
    data.add(new DataPoint(3, 3, "B"));
    data.add(new DataPoint(6, 5, "B"));
    data.add(new DataPoint(7, 7, "B"));
    data.add(new DataPoint(8, 8, "A"));
    
    //unknown label
    DataPoint unknown = new DataPoint(5, 6, "?");
    
    int k = 3; //Number of neighbors
    
    String prediction = predict(data, unknown, k);
    
    System.out.println(prediction);
    
    }
}