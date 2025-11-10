package AdditionalTasks;

import java.util.Arrays;
import java.util.Scanner;

public class ClassTasks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int [][] matrix = {
                {12,2,31},
                {41,51,62},
                {73,23,9}
        };


        //Task 2
        int singleNumbers =0, coupleNumbers=0;
        for (int i = 0; i <matrix.length ; i++) {
            for (int j = 0; j <matrix[i].length ; j++) {
                if(matrix[i][j]%2==0){
                    coupleNumbers++;
                }else{
                    singleNumbers++;
                }
            }
        }
        System.out.println("Single numbers count : "+singleNumbers);
        System.out.println("Couple numbers count : "+coupleNumbers+"\n");

        //Task2
        int sumOfRows=0,counter=1;
        for(int[] rows : matrix){
            for(int element : rows){
                sumOfRows+=element;
            }
            System.out.println("Sum of elements in row "+counter+" : "+sumOfRows);
            sumOfRows=0;
            counter++;
        }
        System.out.println();

        //Task 3
        int maxNumberOfArr=matrix[0][0];
        for(int[] rows : matrix){
            for(int element : rows){
                if(element>maxNumberOfArr){
                    maxNumberOfArr=element;
                }
            }
        }
        System.out.println("Max number in array : "+maxNumberOfArr+"\n");

        //Task 4
        for (int i = 0; i <matrix.length ; i++) {
            for (int j = 0; j <matrix[i].length ; j++) {
                System.out.print("Matrix ["+i+"]"+"["+j+"] : "+matrix[i][j]+"\t\t");
            }
            System.out.println();
        }

        //Task 5

        String[][] strArray = {
                {"apple","pear","banana"},
                {"cherry","watermelon","orange"},
                {"peach","strawberry","grape"}
        };
        System.out.print("\nFruit check in array : ");
        String fruit = input.nextLine();
        boolean isFound=false;

        for (int i = 0; i <matrix.length ; i++) {
            for (int j = 0; j <matrix[i].length ; j++) {
                if(fruit.equalsIgnoreCase(strArray[i][j])){
                    isFound=true;
                    break;
                }
            }
        }
        if(isFound){
            System.out.println("There is "+fruit.toUpperCase()+" in array");
        }else{
            System.out.println("There is not "+fruit.toUpperCase()+" in array");
        }

        //Task 6
        double[][] scoresMatrix = {
                {14.52,205,72.15},
                {74.52,145,18.4},
                {43.47,50,76}
        };
        double sumAllScores=0,allScoresCount=0,averageScore;
        for (int i = 0; i <scoresMatrix.length ; i++) {
            for (int j = 0; j <scoresMatrix[i].length ; j++) {
                sumAllScores+=scoresMatrix[i][j];
                allScoresCount++;
            }
        }
        averageScore = sumAllScores/allScoresCount;
        System.out.println("\nAverage score :" +averageScore);
        System.out.println("Sum of all scores : "+sumAllScores);
        System.out.println("Count of scores : "+allScoresCount);


        //Task Sort
        for(int [] row : matrix){
            Arrays.sort(row);
        }
        for (int i = 0; i <matrix.length ; i++) {
            for (int j = 0; j <matrix[i].length ; j++) {
                System.out.print("Matrix ["+i+"]"+"["+j+"] : "+matrix[i][j]+"\t\t");
            }
            System.out.println();
        }





    }
}



