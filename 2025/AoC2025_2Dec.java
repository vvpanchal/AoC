import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class AoC2025_2Dec {
    // we have a comma separated, hyphenated range. Need to identify numbers in these ranges that are made up of repeated characters and then sum up these numbers

    static long sumOfProductIDs = 0L;

    public static void main(String[] args) {
        
        try {
            File myObj = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_2Dec.txt");

            Scanner myReader = new Scanner(myObj);

            while (myReader.hasNextLine()) {
                
                String str = myReader.nextLine();
                solve2Dec (str);
                
            }
            
            myReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

    }

    static void solve2Dec (String inputStr) {
        String [] arrayOfRanges = inputStr.split(",");
        //printArray (arrayOfRanges);

        for (int i = 0; i < arrayOfRanges.length; i++) checkIfMalformedProductID (arrayOfRanges[i]);
        System.out.println("Sum of malformed ProductIDs: " + sumOfProductIDs);

    }

    
    static void checkIfMalformedProductID (String range){

        String [] workingArr = range.split("-");
        //System.out.println(workingArr[0] + " - " + workingArr[1]);

        long startOfRange = Long.parseLong (workingArr[0]);
        long endOfRange = Long.parseLong (workingArr[1]);

        for (long i = startOfRange; i < endOfRange + 1; i++){
            //if(isMalformed (i)) sumOfProductIDs = sumOfProductIDs + i;
            if(isMalformed_Part2 (i)) {
                //System.out.println(i);
                sumOfProductIDs = sumOfProductIDs + i;
            }
        }
        
    }

    static boolean isMalformed (long l){

        String num =  String.valueOf(l);
        if (num.length() % 2 != 0) return false; // does not contain even number of digits

        int halfLength = num.length() / 2;
        String firstPart = num.substring(0, halfLength);
        String secondPart = num.substring(halfLength);

        if (firstPart.equals(secondPart)) {
            //System.out.println ("malformed ProductID: " + num);
            return true;
        }

        return false;
    }

    static int [] getPrimeFactors (int m) {

        int [] primes = new int [] {2, 3, 5, 7, 11, 13, 17};
        ArrayList <Integer> workingCopy = new ArrayList<Integer>();

        for (int i = 0; i < primes.length; i++){
            if (m%primes[i] == 0) workingCopy.add(primes[i]);
        }

        return convertArrayListToArray(workingCopy);

    }

    static int[] convertArrayListToArray(List<Integer> integers) {
        int[] ret = new int[integers.size()];
        for (int i=0; i < ret.length; i++)
        {
            ret[i] = integers.get(i).intValue();
        }
        return ret;
    }
    
    static boolean isMalformed_Part2 (long l){

        String num =  String.valueOf(l);

        if (num.length() == 1) return false;

        // check if all chars are the same
        boolean flag = true;
        for(int i = 1; i< num.length(); i++) {
            if(num.charAt(i) != num.charAt(0)) flag = false;
        }
        if (flag) return true; // all chars are the same, no more comparison needed
        //

        int [] factors = getPrimeFactors(num.length());
        if (factors.length == 0) return false; // length is prime and not all chars are the same

        //Now we divide num into equal sized chunks and compare these chunks

        for (int i = 0; i < factors.length; i++){
            if (compareChunks(num, factors[i])) return true; //if chunks of num of size factors[i] are all same then we can return true, as in num is malformed
        }

        return false;
    }

    static boolean compareChunks (String number, int factor) {
        
        int chunkLength = number.length() / factor;
        String firstPart = number.substring(0, chunkLength);
        for (int x = 1; x < factor; x++){
            if (!firstPart.equals(number.substring(chunkLength*x, chunkLength*(x+1)))) return false;
        }
        return true;
    }
    
    static void printArray (String [] arrayToBePrinted){
        for (int i = 0; i < arrayToBePrinted.length; i++) System.out.println (arrayToBePrinted[i]);
    }


}