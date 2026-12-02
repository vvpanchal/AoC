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


public class AoC2026_2Dec {

	public static void main(String[] args) {
        
    	int result = 0;
    	        
        try {
            File myObj = new File("AoC_2026_2Dec.txt");
            //File myObj = new File("./testData.txt");
            Scanner myReader = new Scanner(myObj);
            int currentPos = 0;
            int offset = 0;
            
            int [] distance = {6, 1, 2, 3, 4, 5};
            HashMap <Character, Integer> charMap = new HashMap<Character, Integer>();
            charMap.put('r', 0);
            charMap.put('o', 1);
            charMap.put('y', 2);
            charMap.put('g', 3);
            charMap.put('b', 4);
            charMap.put('v', 5);
            
            HashMap <Character, Integer> freqMap = new HashMap<Character, Integer>();
            
            while (myReader.hasNextLine()) {
            	
                String str = myReader.nextLine(); 
                for (int i = 0; i < str.length(); i++) {
                	char ch = str.charAt(i);
                	freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
                }
            	//String str = "vvvvvv";
                /* Part 1 solution
                for (int i = 0; i < str.length(); i++) {
                	char ch = str.charAt(i);
                	int hop = offset + charMap.get(ch);
                	hop = hop % 6;
                	offset = 6 - charMap.get(ch);
                	result = result + distance[hop];
                }
                */
                
            }
            System.out.println (freqMap); // ended up calculating part 2 off a calculator with the printed Frequency Map!
            
            char [] preferredOrder = { 'r', 'v', 'b', 'g', 'y', 'o'};
            int toBeSubtracted = 0;
            
            for (int i = 0; i < preferredOrder.length; i++) {
            	toBeSubtracted ++;
            	result = result + 6*(int)freqMap.getOrDefault(preferredOrder[i], 0);
            }
            
            result = result - 5; //once for every jump from red to violet to blue
            
            
            
            System.out.println (result);

            
            myReader.close();
            
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }



    }

    

}



