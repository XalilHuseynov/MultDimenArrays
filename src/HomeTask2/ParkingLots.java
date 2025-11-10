
package HomeTask2;

import java.util.Arrays;
import java.util.Scanner;

public class ParkingLots {
    private int rows;
    private int columns;
    private String [][] parkingArray ;
    Scanner input = new Scanner(System.in);
    public ParkingLots(int rows, int columns ) {
        this.rows = rows;
        this.columns = columns;
        parkingArray = new String [rows][columns];
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getColumns() {
        return columns;
    }

    public void setColumns(int columns) {
        this.columns = columns;
    }

    public String[][] getParkingArray() {
        return parkingArray;
    }

    public void setParkingArray(String[][] parkingArray) {
        this.parkingArray = parkingArray;
    }

    public void readParking(){
        System.out.println("\uD83D\uDCCBParking plan");
        for(String [] row : parkingArray){
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
    }

    public void addParking(){
        System.out.print("Enter row : ");
        int row = input.nextInt();
        System.out.print("Enter column : ");
        int column = input.nextInt();
        System.out.print("Enter plate you want to add parking : ");
        input.nextLine();
        String plate = input.nextLine();
        if(row>=0 && row<rows && column>=0 && column<columns){
            if(parkingArray[row][column]==null){
                parkingArray[row][column] = plate;
                System.out.println(plate+" is parked in ["+row+"]["+column+"]\n");
            }else {
                System.out.println("This lot is occupied\n");
            }
        }else{
            System.out.println("Index out. Parking unsuccessful\n");
        }
    }

    public void checkParking (){
        System.out.print("Enter plate you want to check : ");
        String plate=input.nextLine();
        boolean isExist = false;
        for (int i = 0; i <rows ; i++) {
            for (int j = 0; j <columns ; j++) {
                if(plate.equalsIgnoreCase(parkingArray[i][j])){
                    System.out.println("✅"+plate+" is parked in ["+i+"]["+j+"]\n");
                    isExist=true;
                }
            }
        }
        if(!isExist){
            System.out.println(plate+" has not parked\n");
        }
    }

    public void deleteParking(){
        System.out.print("Enter plate you want to delete from parking : ");
        String plate= input.nextLine();
        boolean isExist=false;
        for (int i = 0; i <rows ; i++) {
            for (int j = 0; j <columns ; j++) {
                if(plate.equalsIgnoreCase(parkingArray[i][j])){
                    parkingArray[i][j]=null;
                    System.out.println("\uD83D\uDDD1"+plate+" is deleted from lot ["+i+"]["+j+"]\n");
                    isExist=true;
                }
            }
        }
        if(!isExist){
            System.out.println(plate+" already was not in parking. Delete is unsuccessful");
        }

    }



}