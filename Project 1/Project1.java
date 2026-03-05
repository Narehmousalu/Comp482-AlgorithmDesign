import java.io.File;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Project1 {
     public static void main(String[] args) throws Exception{
        //reads the file 
        File file = new File("input1.txt");
        Scanner sc  = new Scanner(file);
        int size = sc.nextInt();

       int[][]men = new int [size][size];
        for(int i = 0; i <size; i++)
        {
            for(int j = 0; j< size; j++)
            {
                men[i][j] = sc.nextInt()-1;
            }//inner loop 
        }// outter loop end 

        int[][] women  = new int [size][size];
        for(int i = 0; i < size; i++)
        {
            for(int j = 0; j < size; j++)
            {
                women[i][j] = sc.nextInt()-1;
            }//inner loop 
        }// outter loop end 
        sc.close();

        System.out.println("Output when men propose:");
        printOutput(galeShapley( men , women,size));
        System.out.println("Output when women propose:");
        printOutput(galeShapley(women, men,size));
    
    }//main end
    public static int[] galeShapley(int[][] person1, int[][] person2,int size) {

        Queue<Integer> freeList = new LinkedList<>();
        int[] person2Partner = new int[size];
        int[] person1Partner = new int[size];
        int[] nextPerson1 = new int[size];

        for (int i = 0; i < size; i++) {
            freeList.add(i);
        }
        //Let all M and W are free
         for (int i = 0; i < size; i++) {
            person1Partner[i]=-1;
            person2Partner[i]=-1;
        }

        //let w be the highest ranked woman in m's preference to whoome m has not yet proposed 
        int[][] highestRanking = new int[size][size];
        for (int w = 0; w < size; w++) {
            for (int rank = 0; rank < size; rank++) {
                highestRanking[w][person2[w][rank]] = rank;
            }
        }
        //While there is a man m who is free and hasnt proposed every woman 
        while (!freeList.isEmpty()) {

            int m = freeList.remove();

            int w = person1[m][nextPerson1[m]];
            nextPerson1[m]++;
            //if w is free then (m,w) become engaged
            if (person2Partner[w] == -1) {
                person2Partner[w] = m;
                person1Partner[m] = w;
            }
            //else w is currently engage to m'
            else {
                //if w perfers m' to m then m remains free 
                if (highestRanking[w][m] < highestRanking[w][person2Partner[w]]) {
                    person2Partner[w] = m;
                    person1Partner[m] = w;

                    person1Partner[person2Partner[w]] = -1;
                    freeList.add(person2Partner[w]);
                }
                //else w prefers m to m' (m,w) become enages m' becomes free
                else {
                    freeList.add(m);
                }
            }
        }
        //return the set of engaged pairs 
        return person1Partner;
    }//algoirthm ends
//print output in structure 
    public static void printOutput(int[] ary) {
       System.out.print("{");
        for (int i = 0; i < ary.length; i++) {
            System.out.print("(" + (i+1) + "," + (ary[i]+1) + ")");
        }
        System.out.println("}");

    }//end printoutput 
}//class end

