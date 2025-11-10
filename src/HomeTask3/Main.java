package HomeTask3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        String[][] questions = {
                {"Which one is a fruit?", "B", "A) Car", "B) Apple", "C) Chair", "D) Book"},
                {"What is the capital of Azerbaijan?", "A", "A) Baku", "B) Ganja", "C) Qax", "D) London"},
                {"Which one is a day of the week?", "B", "A) Apple", "B) Monday", "C) Chair", "D) Car"},
                {"What is the opposite of hot?", "D", "A) Big", "B) Warm", "C) Red", "D) Cold"}
        };

        int questionIndex=0;
        int wrongChoiceCounter=0;
        boolean isCorrect;
        while(questionIndex<questions.length){
            String question = questions[questionIndex][0];
            System.out.println((questionIndex+1)+". "+question);
            for (int i = 2; i <6 ; i++) {
                System.out.println(questions[questionIndex][i]);
            }
            do{
                String correctAnswer = questions[questionIndex][1];
                isCorrect=validateUserChoice(input, correctAnswer);
                wrongChoiceCounter++;
            }while(!isCorrect);
            System.out.println();
            questionIndex++;
        }
        if(wrongChoiceCounter==0){
            System.out.println("You have not ");
        }
        System.out.println("You totally made "+(wrongChoiceCounter-questionIndex)+" times wrong choice");
        System.out.println("Program ended");
        input.close();
    }

    public static boolean validateUserChoice(Scanner input,String correctAnswer){
        System.out.print("Your answer : ");
        String userChoice;
        userChoice= input.nextLine();
        if(userChoice.toUpperCase().equals(correctAnswer)){
            System.out.println("You answered correctly! \n");
            return true;
        } else if (!userChoice.toUpperCase().equals("A") && !userChoice.toUpperCase().equals("B") && !userChoice.toUpperCase().equals("C") && !userChoice.toUpperCase().equals("D")) {
            System.out.println("Unknown choice !\n");
            return false;
        } else{
            System.out.println("Incorrect ! ! ! \n");
            return false;
        }
    }


}
