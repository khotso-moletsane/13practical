import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.text.DecimalFormat;
import java.util.Random;

public class timeMethods {

    static class Node {
        int key;
        String data;

        public Node(int k, String d) {
            key = k;
            data = d;
        }
    }
    
    public static void main(String[] args) {

        ArrayList<Node> list = new ArrayList<Node>();
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader("ulysses.numbered"));

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.length() >= 5) {

                    String keyPart = line.substring(0, 5);
                    int key = Integer.parseInt(keyPart);
                    String data = line.substring(5).trim();

                    list.add(new Node(key, data));
                }
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("Error reading file.");
            e.printStackTrace();
            return;
        }
        catch (NumberFormatException e) {
            System.out.println("Error converting key.");
            e.printStackTrace();
            return;
        }
        
        // ArrayList Conversion
        Node[] array = list.toArray(new Node[list.size()]);
        int n = array.length;

        DecimalFormat fiveD = new DecimalFormat("0.00000");
        DecimalFormat fourD = new DecimalFormat("0.0000");

        int repetitions = 30;
        Random rand = new Random();
        
        
        

 

    