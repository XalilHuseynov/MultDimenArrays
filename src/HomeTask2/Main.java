package HomeTask2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ParkingLots parking = new ParkingLots(3,3);
        Scanner input = new Scanner(System.in);
        boolean isContinue;
        showMenu();
        do{
            isContinue=callOperation(input,parking);
        }while(!isContinue);


    }

    public static boolean callOperation(Scanner input, ParkingLots park){
        System.out.print("Choose operation : ");
        String operation = input.nextLine();
        while(!operation.equalsIgnoreCase("0") && !operation.equalsIgnoreCase("1") && !operation.equalsIgnoreCase("2")&&!operation.equalsIgnoreCase("3")&&!operation.equalsIgnoreCase("4")&&!operation.equalsIgnoreCase("5")){
            System.out.print("Invalid choice. Make selection again (5 - show menu ) : ");
            operation=input.nextLine();
        }
        switch (operation){
            case "0":
                System.out.println("\nProgram ended...");
                return true;
            case "1":
                park.readParking();
                break;
            case "2":
                park.addParking();
                break;
            case "3":
                park.checkParking();
                break;
            case "4":
                park.deleteParking();
                break;
            case "5":
                showMenu();
                break;
        }
        return false;
    }

    public static void showMenu(){
        System.out.println("0 - exit\n1 - read parking\n2 - add car\n3 - check parking\n4 - delete car\n5 - show menu");
    }

}



