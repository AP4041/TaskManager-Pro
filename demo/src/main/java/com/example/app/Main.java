package com.example.app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;
        
        while(choice != 0){
            System.out.println("------------------------");
            System.out.println("|    TASK MANAGER      |");
            System.out.println("------------------------");
            System.out.println("1. Manage Projects");
            System.out.println("2. Manage Tasks(not compeleted!)");
            System.out.println("3. View Dashboard(not compeleted!)");
            System.out.println("4. Search & Filter Tasks(not compeleted!)");
            System.out.println("0. Exit");

            System.out.println("Enter your choice : ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    ManageProject.showMenu(input);
                    break;
                case 2:
                    System.out.println("not completed!");
                    break;
                case 3:
                    System.out.println("not completed!");
                    break;
                case 4:
                    System.out.println("not completed!");
                    break;
                case 0:
                     System.out.println("Exit.");
                    return;

                default:
                    System.out.println("Wrong option!");
            }
        }
    }
}
