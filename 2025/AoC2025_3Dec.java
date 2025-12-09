import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class AoC2025_3Dec {
    
    static int result_p1 = 0;
    static long result_p2 = 0;
    public static void main(String[] args) {
        
        try {
            File myObj = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_3Dec.txt");

            Scanner myReader = new Scanner(myObj);

            while (myReader.hasNextLine()) {
                
                String str = myReader.nextLine();
                //solve3Dec_Part1 (str);
                solve3Dec_Part2 (str);
                
            }
            
            myReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        //System.out.println("Result for part1: " + result_p1);
        System.out.println("Result for part2: " + result_p2);

    }

    static void solve3Dec_Part1 (String inputStr) {
        
        int firstDigit = Character.getNumericValue(inputStr.charAt(0));
        int secondDigit = 0;

        int len = inputStr.length();

        for (int i = 1; i < len-1; i++){
            int nextNum = Character.getNumericValue(inputStr.charAt(i));
            if (firstDigit < nextNum) {
                secondDigit = 0;
                firstDigit = nextNum;
            } else if (secondDigit < nextNum) secondDigit = nextNum;
            //System.out.println(firstDigit + " " + secondDigit);
        }

        if ( secondDigit < Character.getNumericValue(inputStr.charAt(len-1)) ) secondDigit = Character.getNumericValue(inputStr.charAt(len-1));
        //System.out.println(inputStr + " : " + firstDigit + " " + secondDigit);
        result_p1 = result_p1 + firstDigit*10 + secondDigit;

    }

    static void solve3Dec_Part2 (String inputStr) {
        
        int len = inputStr.length();

        int [] startPos = new int [] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        int [] endPos = new int [] {len - 11, len - 10, len - 9, len - 8, len - 7, len - 6, len - 5, len - 4, len - 3, len - 2, len - 1, len};
        int [] digits = new int [12] ;
        int maxPos = 0;

        for (int i = 0; i < digits.length; i++){
            //test failing for test data: 234234234234278
            digits[i] = Character.getNumericValue(inputStr.charAt(startPos[i]));
            maxPos = startPos[i] + 1;
            //System.out.println("For digit: " + i + " checking for max in: " + inputStr.substring(startPos[i], endPos[i])  + " starting at " + startPos[i] + " looking till " + endPos[i] );
            for (int j = startPos[i]; j < endPos[i]; j++){
                
                if (digits[i] < Character.getNumericValue(inputStr.charAt(j))) {
                    digits[i] = Character.getNumericValue(inputStr.charAt(j));
                    maxPos = j+1;
                }
                
            }

            if (i < 11 ) startPos[i+1] = maxPos;

            result_p2 = result_p2 + (long) (digits[i]*Math.pow(10,(11-i)));
        }

        //for (int k = 0; k < digits.length; k++) System.out.print(digits[k]);
        //System.out.println("");
        
    }

}