package lastpencil;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static int totalPencilAmount;
    static String currentPlayer;

    public static void main(String[] args) {
        start();
    }

    static void start() {
        setUpPencils();
        setUpPlayers();
        game();
    }

    static void setUpPencils() {
        System.out.println("How many pencils would you like to use:");
        Scanner scanner = new Scanner(System.in);

        String amountOfPencils = scanner.nextLine();

        String checkNumeric = isNumeric(amountOfPencils);
        String checkIfZero = isNotZero(checkNumeric);

        totalPencilAmount = Integer.parseInt(checkIfZero); //total of Pencils
    }

    public static String isNumeric(String input) {
        Scanner scanner = new Scanner(System.in);

        while(true) {
            char[] checkIfNumber = input.toCharArray();
            boolean allDigits = true;

            for (int i = 0; i < checkIfNumber.length; i++) {
                if (!Character.isDigit(checkIfNumber[i])) {
                    allDigits = false;
                    break;
                }
            }

            if (allDigits) {
                return input;
            } else {
                System.out.println("The number of pencils should be numeric");
                input = scanner.nextLine();
            }
        }
    }

    public static String isNotZero(String input){
        Scanner scanner = new Scanner(System.in);


        while(true){
            boolean isZero = true;

            if (input.equals("0")) {
                isZero = false;
            }

            if(isZero) {
                return input;
            } else {
                System.out.println("The number of pencils should be positive");
                input = scanner.nextLine();
                input = isNumeric(input);
            }
        }
    }

    static void setUpPlayers() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Who will be the first (John, Jack)");
        String inputName = scanner.nextLine();

        String checkedName = checkName(inputName);
        currentPlayer = checkedName;
    }

    public static String checkName(String inputName) {
        Scanner scanner = new Scanner(System.in);

        while(true) {
            boolean isName = true;

            if (!inputName.equals("John") && !inputName.equals("Jack")) {
                isName = false;
            }

            if (isName) {
                return inputName;
            } else {
                System.out.println("Choose between 'John' and 'Jack'");
                inputName = scanner.next();
            }
        }
    }

    static void game() {
        Scanner scanner = new Scanner(System.in);
        while(totalPencilAmount > 0) {
            printPencils(totalPencilAmount);

            if (currentPlayer.equals("John")) {
                getUserMove();
            } else {
                getBotMove();
            }

            switchPlayer();

            printWinner();

        }
        scanner.close();
    }

    static void printPencils(int amount) {
        for (int i = 0; i < amount; i++) {
            System.out.print("|");
        }
        System.out.println();
    }

    static void getUserMove() {
        Scanner sc = new Scanner(System.in);
        int amount;
        System.out.println(currentPlayer + "'s turn!");

        while(true) {
            try {
                amount = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Possible values: '1', '2' or '3'");
                sc.nextLine(); // Scanner-Puffer leeren
                continue;      // nächste Runde in der Schleife
            }

            if (amount < 1 || amount > 3) {
                System.out.println("Possible values: '1', '2' or '3'");
                continue;
            }

            if (amount > totalPencilAmount) {
                System.out.println("too many pencils");
                continue;
            }

            break;
        }
        totalPencilAmount -= amount;
    }

    static void getBotMove() {
        System.out.println(currentPlayer + "'s turn!");
        Random random = new Random();
        int move;

        if (totalPencilAmount == 1) {
            move = 1;
        } else if (totalPencilAmount % 4 == 1) {
            move = random.nextInt(3) + 1;
        } else if (totalPencilAmount % 4 == 3) {
            move = 2;
        } else if (totalPencilAmount % 4 == 2) {
            move = 1;
        } else {
            move = 3;
        }

        System.out.println(move);
        totalPencilAmount -= move;
    }

    static void switchPlayer() {
        if (currentPlayer.equals("John")) {
            currentPlayer = "Jack";
        } else {
            currentPlayer = "John";
        }
    }

    static void printWinner() {
        if (totalPencilAmount == 0) {
            System.out.println("Congratulations! " + currentPlayer + " won!");
        }
    }
}



