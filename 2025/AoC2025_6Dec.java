import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class AoC2025_6Dec {
    public static void main(String[] args) {

        int numOfNums = 0;
        int numOfLines = 0;
        //get number of rows and columns. one pass of the input file
        try {
            File myObj = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_6Dec.txt");
            Scanner myReader = new Scanner(myObj);
            String data = myReader.nextLine();
            String[] myArray = data.trim().split("\\s+");
            numOfNums = myArray.length;
            //System.out.println(myArray.toString());
            //print(myArray);
            myReader.close();


            Scanner newReader = new Scanner(myObj);
            while (newReader.hasNextLine() ) {
                numOfLines++;
                newReader.nextLine();
            }
            newReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        //System.out.println(numOfLines + " " +numOfNums);

        //read the file again and store data in a 2D matrix

        String [] [] inputMatrix = new String [numOfLines] [numOfNums];
        int cnt = 0;
        try {
            File myFile = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_6Dec.txt");
            Scanner myScanner = new Scanner(myFile);
            while (myScanner.hasNextLine() ) {
                String lineData = myScanner.nextLine();
                inputMatrix[cnt] = lineData.trim().split("\\s+");
                //print(lineData.trim().split("\\s+"));
                cnt++;
             }
            myScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        //printArr(inputMatrix);
        //System.out.println("");
        //printArr(transposeMatrix(inputMatrix));
        Long result = solveP1(transposeMatrix(inputMatrix));

        System.out.println(result);

    }

    static void print (String [] arrToPrint){
        for (int i = 0; i < arrToPrint.length; i++) System.out.print(arrToPrint[i] + ", ");
        System.out.println("");
    }

    static String [] [] transposeMatrix (String [] [] inputMatrix) {
        int y = inputMatrix[0].length;
        int x = inputMatrix.length;
        //System.out.println("X: " + x + ", " + y);
        String [] [] resultMatrix = new String [y] [x];

        for (int i = 0; i < x; i++){
            for (int j = 0; j < y; j++){
                //System.out.println(i + ", " + j);
                resultMatrix[j][i] = inputMatrix[i][j];
            }
        }

        return resultMatrix;

    }

    static long solveP1 (String [] [] ipGrid){
        long res = 0l;
        for (int i = 0; i < ipGrid.length; i++){

            res = res + doMath (ipGrid[i]);

        }
        return res;
    }

    static long doMath (String [] ipArray) {
        long retVal = 0l;
        int len = ipArray.length;
        if (ipArray[len-1].equals("+")) {
            for (int i = 0; i < len -1; i++){
                retVal = retVal + Long.parseLong(ipArray[i]);
            }
        } else {
            if (retVal == 0) retVal = 1;
            for (int i = 0; i < len -1; i++){
                retVal = retVal * Long.parseLong(ipArray[i]);
            }
        }

        return retVal;
    }

    static void printArr (String [] [] arrToBePrinted){
        int x = arrToBePrinted[0].length;
        int y = arrToBePrinted.length;
        for (int i = 0; i < y; i++){
            for (int j = 0; j < x; j++){
                System.out.print(arrToBePrinted[i][j] + " ");
            }
            System.out.println("");
        }
    }

}