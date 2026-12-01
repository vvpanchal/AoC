package YoWorld;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


public class AoC2026_1Dec {

	public static HashMap<Integer, Integer> sortByValue(HashMap<Integer, Integer> myHashMap)
	 {
	     List<Map.Entry<Integer, Integer> > myList  = new LinkedList<Map.Entry<Integer, Integer> >(myHashMap.entrySet());
	     Collections.sort( myList, new Comparator<Map.Entry<Integer, Integer> >() {
	             public int compare( Map.Entry<Integer, Integer> object1, Map.Entry<Integer, Integer> object2) {
	                 return (object2.getValue()).compareTo(object1.getValue()); //descending
	                 //return (object1.getValue()).compareTo(object2.getValue()); //ascending
	             }
	         }
	     );

	     HashMap<Integer, Integer> result = new LinkedHashMap<Integer, Integer>();
	     
	     for (Map.Entry<Integer, Integer> myMap : myList) {
	         result.put(myMap.getKey(), myMap.getValue());
	     }
	     
	     return result;
	 }

	
    public static void main(String[] args) {
        
    	//PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    	HashMap <Integer, Integer> frequencyMap = new HashMap<>();
    	        
        try {
            File myObj = new File("AoC_2026_1Dec.txt");
            //File myObj = new File("./testData.txt");
            Scanner myReader = new Scanner(myObj);
            int productTopThree = 1;

            while (myReader.hasNextLine()) {
                
                String str = myReader.nextLine();
                //String [] charArray = str.split(",");
                //grid [Integer.parseInt(charArray[0])][Integer.parseInt(charArray[1])] = '#';
                //num++;
                int x = Integer.parseInt(str);
                frequencyMap.put(x, frequencyMap.getOrDefault(x, 0) + 1);
            	
                //maxHeap.offer(x);
                
            }
            
            HashMap <Integer, Integer>  sortedHashMap = sortByValue (frequencyMap);
            List<Map.Entry<Integer, Integer>> sortedByValuesList = new ArrayList<>(sortedHashMap.entrySet());
            //Map.Entry<Integer, Integer> workingMap = (Entry<Integer, Integer>) sortedHashMap.entrySet();
            for (int i = 0; i < 3; i++) {
            	//System.out.println(maxHeap.peek());
            	productTopThree = productTopThree * sortedByValuesList.get(i).getKey();
            }
            
            //for (Map.Entry<Integer, Integer> entry : sortedHashMap.entrySet()) {
               //System.out.println("Key : " + entry.getKey()  + ", Value : " + entry.getValue());
            //}
            
            System.out.println (productTopThree);

            
            myReader.close();
            
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }



    }

    

}
