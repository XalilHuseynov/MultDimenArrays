package HomeTask1;

import java.util.Arrays;
import java.util.Scanner;

public class School {
    private int row;
    private int column;
    private String [][] array;

    public School(int row, int column) {
        this.row = row;
        this.column = column;
        this.array=new String[row][column];
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public String[][] getArray() {
        return array;
    }

    public void setArray(String[][] array) {
        this.array = array;
    }

    public void readSeats (){
        for(String [] row : array){
            System.out.println(Arrays.toString(row));
        }
    }

    public void updateSeats(){
        Scanner input = new Scanner(System.in);
        System.out.print("Write row : ");
        int row = input.nextInt();
        System.out.print("Enter column : ");
        int column = input.nextInt();
        input.nextLine();
        System.out.println("Enter name you want to add  : ");
        String name = input.nextLine();
        input.nextLine();
        if(row>= 0 && row<this.row && column>=0 && column<this.column){
            if(array[row][column]==null){
                array[row][column]=name;
                System.out.println(name+" is added to ["+row+"]["+column+"]");
            }else{
                System.out.println("Update unsuccessful. This belongs to "+array[row][column]);

            }
        }else{
            System.out.println("Index out. Update unsuccessful");
        }
    }

    public void checkSeats(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter name for check : ");
        String name = input.nextLine();
        boolean isExist=false;
        for (int i = 0; i < row ; i++) {
            for (int j = 0; j < column; j++) {
                if(name.equalsIgnoreCase(array[i][j])){
                    System.out.println("Student exists. Seat ["+i+"]["+j+"]");
                    isExist=true;
                }
            }
        }
        if(!isExist){
            System.out.println(name+" does not exist");
        }
    }

    public void deleteSeats(){
        System.out.println("Write name you want to delete : ");
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        boolean isExist=false;
        for (int i = 0; i < row ; i++) {
            for (int j = 0; j < column; j++) {
                if(name.equalsIgnoreCase(array[i][j])){
                    System.out.println(name+" is deleted");
                    array[i][j] =null;
                    isExist=true;
                }
            }
        }
        if(!isExist){
            System.out.println(name+" does not exist... Delete is unsuccessful");
        }
    }

}
