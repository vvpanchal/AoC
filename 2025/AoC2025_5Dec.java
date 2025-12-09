import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class AoC2025_5Dec {

    public static void main(String[] args) {

        int numOfRanges = 177; // 4 for test data, for problem data it is 177
        long [] startsOfRanges = new long[numOfRanges];
        long [] endsOfRanges = new long[numOfRanges];

        long [] [] ranges = new long [numOfRanges][numOfRanges];
        int counter = 0;

        int result = 0;
        long resultPart2 = 0l;

        //get number of rows and columns. one pass of the input file
        try {
            File myObj = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_5Dec.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine() && counter < numOfRanges) {
                String data = myReader.nextLine();
                String[] myArray = data.split("-");
                startsOfRanges[counter] = Long.parseLong(myArray[0]);
                endsOfRanges[counter] = Long.parseLong(myArray[1]);
                ranges[counter][0] = Long.parseLong(myArray[0]);
                ranges[counter][1] = Long.parseLong(myArray[1]);
                counter++;
            }

            long [] [] resultArrayRanges = new long[numOfRanges][numOfRanges];
            resultArrayRanges = merge (ranges);

            for ( int i = 0; i <resultArrayRanges.length; i++) {
                resultPart2 = resultPart2 + resultArrayRanges[i][1] - resultArrayRanges[i][0] + 1;
            }



            /* 
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                if (data == "") continue;
                long myNum = Long.parseLong(data);

                for ( int i = 0; i <numOfRanges; i++) {
                    if(myNum >= startsOfRanges[i] && myNum <= endsOfRanges[i]){
                        result++;
                        break;
                    }
                }


            }
            */

            System.out.println(resultPart2);
            myReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

    }

    
    // code to merge intervals - only efficiency angle
    public static long[][] merge(long[][] intervals) {
        if(intervals.length == 0) 
            return intervals;
        
        List<long[]> list = new ArrayList();
        
        java.util.Arrays.sort(intervals, 
            new java.util.Comparator<long[]>() {
                public int compare(long[] a, long[] b) {
                    return Long.compare(a[0], b[0]);
                }
            }
        );


        long[] in = intervals[0];
        int i = 1;
        while(i < intervals.length) {
            if(intervals[i][0] > in[1]) {
                list.add(in);
                in = intervals[i];
            } else {
                in[1] = Math.max(intervals[i][1], in[1]);
            }
            i++;
        }
        list.add(in);
        
        return list.toArray(new long[list.size()][]);
    }
    



}