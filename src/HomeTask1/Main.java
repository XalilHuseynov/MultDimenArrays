package HomeTask1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        School room = new School(3,3);
        boolean isContinue = false;
        showMenu();
        do{
            isContinue = callOperation(room,input);
        }while(isContinue);

    }

    public static boolean callOperation(School room, Scanner input){
        System.out.print("Make a choice : ");
        String operation = input.nextLine();
        while(!operation.equalsIgnoreCase("0") && !operation.equalsIgnoreCase("1") && !operation.equalsIgnoreCase("2") && !operation.equalsIgnoreCase("3") && !operation.equalsIgnoreCase("4")&&!operation.equalsIgnoreCase("5")){
            System.out.print("Selection is invalid. try again (press 5 for show menu ): ");
            operation=input.nextLine();
        }
        switch (operation){
            case "0":
                System.out.println("Program ended");
                return false;
            case "1":
                room.checkSeats();
                return true;
            case "2":
                room.deleteSeats();
                return true;
            case "3":
                room.updateSeats();
                return true;
            case "4":
                room.readSeats();
                return true;
            case"5":
                showMenu();
                return true;
        }
        return false;
    }

    public static void showMenu(){
        System.out.println("0 - exit\n1 - check student\n2 - delete student\n3 - add student\n4 - read seats\n5 - show menu");
    }

}


