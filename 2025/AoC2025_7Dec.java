import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class AoC2025_7Dec {
    static Node root;
    public static void main(String[] args) {
        
        int count = 0;
        int count_part2 = 0;
        int rows = 0;
        int columns = 0;

        //get number of rows and columns. one pass of the input file
        try {
            File myObj = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_7Dec.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                rows++;
                columns = data.length();

            }
            //System.out.println(rows + " " + columns);
            myReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        //initialize 2D array and take input
        char [] [] grid = new char [rows][columns];

        try {
            File myObj = new File("C:\\Users\\vpanchal\\java\\AoC\\2025\\AoC_2025_7Dec.txt");
            Scanner myReader = new Scanner(myObj);
            int r = 0;

            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();

                for (int i=0; i < data.length(); i++) {
                    grid[r][i] = data.charAt(i);
                }
                r++;

            }
            myReader.close();
            
            
            count = goFigure (grid);
            //count_part2 = goFigure2 (grid);

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        System.out.println (count) ;
        
    }

    private static int goFigure(char [] [] grid) {
        if (grid == null) return 0; //just in case I return to form and *&^% up!
        int ans = 0;
        int y = grid.length;
        int x = grid[0].length;

        for (int i = 0; i < y;i++) {
            for(int j = 0; j < x; j++){

                if(grid[i][j] == 'S') {
                    Node node = new Node();
                    root = node;
                    if ( (i+1 < y)) {
                        if(grid[i+1][j] == '.') grid[i+1][j] = '|';
                        if(grid[i+1][j] == '^') grid[i+1][j] = 'X';
                    }
                    continue;
                } else if(grid[i][j] == '|') {
                    if ( (i+1 < y)) {
                        if(grid[i+1][j] == '.') grid[i+1][j] = '|';
                        if(grid[i+1][j] == '^') grid[i+1][j] = 'X';
                    }
                    continue;
                } else if ( grid[i][j]== 'X'){
                    if ( (i+1 < y) && (j-1 >= 0) ) {
                        if(grid[i+1][j-1] == '.') {
                            grid[i+1][j-1] = '|';
                            //ans++;
                        }
                        if(grid[i+1][j-1] == '^') {
                            grid[i+1][j-1] = 'X';
                            //ans++;
                        }
                    }
                    if ( (i+1 < y) && (j+1 <x) ) {
                        if(grid[i+1][j+1] == '.') {
                            grid[i+1][j+1] = '|';
                            //ans++;
                        }
                        if(grid[i+1][j+1] == '^') {
                            grid[i+1][j+1] = 'X';
                            //ans++;
                        }
                    }
                    continue;
                }

            }
        }
        printArr(grid);

        for (int i = 0; i < y;i++) {
            for(int j = 0; j < x; j++){
                if(grid[i][j] == 'X') ans++;
            }
        }
        return ans;

    }

    private static boolean isAccessible (char [] [] grid, int x, int y ) {
        if (grid[x][y] !='@') return false;
        int neighbours = 0;
        int rows = 0;
        int columns = 0;

        rows = grid.length;
        columns = grid[0].length;

        if ( (x+1>=0) && (x+1<rows) && (y>=0) && (y<columns) && grid [x+1] [y] == '@' ) neighbours++;
        if ( (x-1>=0) && (x-1<rows) && (y>=0) && (y<columns) && grid [x-1] [y] == '@' ) neighbours++;
        if ( (x>=0) && (x<rows) && (y+1>=0) && (y+1<columns) && grid [x] [y+1] == '@' ) neighbours++;
        if ( (x>=0) && (x<rows) && (y-1>=0) && (y-1<columns) && grid [x] [y-1] == '@' ) neighbours++;
        if ( (x+1>=0) && (x+1<rows) && (y+1>=0) && (y+1<columns) && grid [x+1] [y+1] == '@' ) neighbours++;
        if ( (x-1>=0) && (x-1<rows) && (y-1>=0) && (y-1<columns) && grid [x-1] [y-1] == '@' ) neighbours++;
        if ( (x+1>=0) && (x+1<rows) && (y-1>=0) && (y-1<columns) && grid [x+1] [y-1] == '@' ) neighbours++;
        if ( (x-1>=0) && (x-1<rows) && (y+1>=0) && (y+1<columns) && grid [x-1] [y+1] == '@' ) neighbours++;

        if (neighbours < 4) return true;

        return false;
    }

    //from stackoverflow - making a copy of a 2D array
    public static char[][] copy(final char[][] array) {
        if (array != null) {
            final char[][] copy = new char[array.length][];
    
            for (int i = 0; i < array.length; i++) {
                final char[] row = array[i];
    
                copy[i] = new char[row.length];
                System.arraycopy(row, 0, copy[i], 0, row.length);
            }
    
            return copy;
        }
    
        return null;
    }

    private static int goFigure2(char [] [] grid) {
        if (grid == null) return 0; //just in case I return to form and *&^% up!
        int total = 0;
        
        int ans = 1;
        while (ans != 0) {
            ans = 0;
            char [] [] updated = copy (grid);

            for (int i = 0; i < grid.length;i++) {
                for (int j =0; j < grid[i].length; j++){
                    if (isAccessible2 (grid, updated, i, j)) {
                        ans++;
                        total++;
                        updated [i][j] = '.';
                    }
                }
            }
            grid = updated; //send the updated grid to remove more accessible rolls
        }
    
        return total;

    }


    private static boolean isAccessible2 (char [] [] grid, char [] [] updated, int x, int y ) {
        if (grid[x][y] !='@') return false;
        int neighbours = 0;
        int rows = 0;
        int columns = 0;

        rows = grid.length;
        columns = grid[0].length;

        if ( (x+1>=0) && (x+1<rows) && (y>=0) && (y<columns) && grid [x+1] [y] == '@' ) neighbours++;
        if ( (x-1>=0) && (x-1<rows) && (y>=0) && (y<columns) && grid [x-1] [y] == '@' ) neighbours++;
        if ( (x>=0) && (x<rows) && (y+1>=0) && (y+1<columns) && grid [x] [y+1] == '@' ) neighbours++;
        if ( (x>=0) && (x<rows) && (y-1>=0) && (y-1<columns) && grid [x] [y-1] == '@' ) neighbours++;
        if ( (x+1>=0) && (x+1<rows) && (y+1>=0) && (y+1<columns) && grid [x+1] [y+1] == '@' ) neighbours++;
        if ( (x-1>=0) && (x-1<rows) && (y-1>=0) && (y-1<columns) && grid [x-1] [y-1] == '@' ) neighbours++;
        if ( (x+1>=0) && (x+1<rows) && (y-1>=0) && (y-1<columns) && grid [x+1] [y-1] == '@' ) neighbours++;
        if ( (x-1>=0) && (x-1<rows) && (y+1>=0) && (y+1<columns) && grid [x-1] [y+1] == '@' ) neighbours++;

        if (neighbours < 4) return true;

        return false;
    }

    static void printArr (char [] [] arrToBePrinted){
        int x = arrToBePrinted[0].length;
        int y = arrToBePrinted.length;
        for (int i = 0; i < y; i++){
            for (int j = 0; j < x; j++){
                System.out.print(arrToBePrinted[i][j] + " ");
            }
            System.out.println("");
        }
    }

    static class Node {
        String name;
        Node [] childNodes;
        boolean isLeafNode;
    }
}