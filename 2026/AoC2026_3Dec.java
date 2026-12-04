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


public class AoC2026_3Dec {

	public static void main(String[] args) {
        
		int count = 0;
        int count_part2 = 0;
        int rows = 0;
        int columns = 0;

        //get number of rows and columns. one pass of the input file
        try {
            File myObj = new File("AoC_2026_3Dec.txt");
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

        //initialise 2D array and take input
        char [] [] grid = new char [rows][columns];

        try {
            File myObj = new File("AoC_2026_3Dec.txt");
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
            
            
            //count = goFigure (grid);
            count_part2 = goFigure2 (grid);

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        //printCharGrid(grid);
        //System.out.println (count);
        System.out.println (count_part2);
        
    }
	
	private static int goFigure(char[][] workingGrid) {
		int numOfSquares = 0;
		for(int i = 0; i < workingGrid.length;i++) {
			for(int j = 0; j < workingGrid[0].length; j++) {
				if (workingGrid[i][j] == '#') {
					//System.out.println ("i = " + i);
					//System.out.println ("j = " + j);
					numOfSquares = numOfSquares + countSquaresFromHere (workingGrid, i, j);
				}
			}
			System.out.println("");
		}
		return numOfSquares;
	}
	
	private static int goFigure2(char[][] workingGrid) {
		int numOfSquares = 0;
		for(int i = 0; i < workingGrid.length;i++) {
			for(int j = 0; j < workingGrid[0].length; j++) {
				if (workingGrid[i][j] == '#') {
					//System.out.println ("i = " + i);
					//System.out.println ("j = " + j);
					numOfSquares = numOfSquares + countSquaresFromHere2 (workingGrid, i, j);
				}
			}
			//System.out.println("");
		}
		return numOfSquares;
	}

	private static int countSquaresFromHere(char[][] workingGrid, int i, int j) {
		//scan the line to the right to see if there are any stars, else no squares for the star found at i,j
		int num = 0;
		int sizeX = workingGrid.length;
		int sizeY = workingGrid[0].length;
		
		int n = 1;
		for (int y = j+1; y < sizeY; y++) {
			//n++;
			if (workingGrid[i][y] == '#') {
				if (i+n < sizeX  && y-n >= 0) {
					if (workingGrid[i+n][y]=='#' && workingGrid[i+n][y-n]=='#') { 
						System.out.println("Found square at:" + i + "," + j + "-->" + i + "," + y + "::" + (i+n) + "," + y + "-->" + (i+n) + "," + (y-n));
						num++;
					}
				}
			}
			n++;
		}

		
		return num;
	}
	
	private static int countSquaresFromHere2(char[][] workingGrid, int i, int j) {
		//scan the line to the right and below to see if there are any stars, else no squares for the star found at i,j
		int num = 0;
		int sizeX = workingGrid.length;
		int sizeY = workingGrid[0].length;
		//System.out.println("First point at: " + i + "," + j);
		//int n = 1;
		for (int x = i; x < sizeX; x++) {
			for (int y = j+1; y < sizeY; y++) {
		
				//n++;
				if (workingGrid[x][y] == '#') {
					//System.out.println("Second point at: " + x + "," + y);
					int dX = x-i;
					int dY = y-j;
					if (y - dX >= 0 && y-dY-dX >= 0 && x + dY < sizeX) {
						if (workingGrid[x + dY][y - dX]=='#' && workingGrid[x + dY - dX][y-dY-dX]=='#') { 
							//System.out.println("Found square at:" + i + "," + j + "-->" + (x) + "," + (y) + "::" + (i-dX) + "," + (y+dX) + "-->" + (i-dX) + "," + (y-dY));
							num++;
						}
					}
				}
				//n++;
			}
		}

		
		return num;
	}

	static void printCharGrid (char [] [] workingGrid) {
		for(int i = 0; i < workingGrid.length;i++) {
			for(int j = 0; j < workingGrid[0].length; j++) {
				System.out.print(workingGrid[i][j]);
			}
			System.out.println("");
		}
	}
	

}



