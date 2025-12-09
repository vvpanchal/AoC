import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class AoC2025_1Dec {

    //static int noOfSteps = 999999;
    
    
    public static void main(String[] args) {
        
        int pos = 50;
        
        try {
            File myObj = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_1Dec.txt");
            //File myObj = new File("./testData.txt");
            Scanner myReader = new Scanner(myObj);
            //int num = 0;
            int direction = 1; //1 for right, -1 for left
            int steps = 0;
            int count = 0;
            boolean flag = false;

            while (myReader.hasNextLine()) {
                flag = false;
                direction = 1;
                steps = 0;
                String str = myReader.nextLine();
                //String [] charArray = str.split(",");
                //grid [Integer.parseInt(charArray[0])][Integer.parseInt(charArray[1])] = '#';
                //num++;
                if (str.charAt(0)=='L') direction = -1;
                steps = (Integer.parseInt(str.substring(1)) %100)* direction;
                count = count + (int)(Integer.parseInt(str.substring(1)) / 100);
                //System.out.println("input line: "+ str + " current Pos: " + pos + " count: " + count);
                if(pos == 0 ) flag = true;
                pos = pos + steps;
                //System.out.println("Updated Pos: " + pos);
                if (pos < 0) {
                    pos = 100 + pos;
                    if (!flag) count++;
                    //System.out.println("Updated Pos: " + pos + " Updated Count: " + count);
                    continue;
                }
                if (pos > 99) {
                    pos = pos - 100;
                    if (!flag) count++;
                    //System.out.println("Updated Pos: " + pos + " Updated Count: " + count);
                    continue;
                }
                if (pos == 0) count++;
                //System.out.println("Updated Pos: " + pos + " Updated Count: " + count);
            }
            

            System.out.println (count);

            
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }



    }

    

}