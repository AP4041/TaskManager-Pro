package com.example.app;

import java.util.Scanner;

public class ManageProject {
    static Project[] projects = new Project[50];
    static int projectCount = 0;

    public static void showMenu(Scanner input) {
        int choice = -1;

        while(choice != 0) {
            System.out.println("-----PROJECT MANAGER-----");
            System.out.println("1. Create New Project");
            System.out.println("2. View All Projects");
            System.out.println("3. Edit Project");
            System.out.println("4. View Project Details ");
            System.out.println("0. Back to Main Menu");

            choice = input.nextInt();

            switch (choice){
                case 1:
                    createProject(input);
                        break;
                case 2:
                    viewALLproject();
                        break;
                case 3:
                    edidProject();
                        break;
                case 4:
                    projectDetails(input);
                        break;
                case 0:
                    return;
                default:
                    System.out.println("Wrong option.");
            }
        }
    }

    private static void createProject (Scanner input){
        if (projectCount >= projects.length){
            System.out.println("the array full.");
            return;
        }
        
        System.out.println("/n-----create new project-----");
        input.nextLine();
        System.out.println("project name :");
        String name = input.nextLine();

        System.out.println("project description :");
        String description = input.nextLine();

        projects [projectCount] = new Project(name, description);
        projectCount++ ;

        System.out.println("project add.");
    }

    private static void viewALLproject(){
        System.out.println("-----project list-----");
        if(projectCount == 0){
            System.out.println("there is no project.");
            return;
        }
        for(int i = 0; i <= projectCount; i++){
            System.out.println((i+1) + " . " + projects[i].name);
            System.out.println((i+2) + " . " + projects[i].description);
            System.out.println((i+3) + " . " + projects[i].taskCount);
            System.out.println((i+4) + " . " + projects[i].getCompelection() + " %");
        }
    }

    private static void edidProject(){
        System.out.println("not compeleted.");
        return;
    }

    private static void projectDetails(Scanner input) {
        if (projectCount == 0){
            System.out.println("there is no project.");
            return;
        }

        viewALLproject();
        System.out.println("choice onr project :");

        int num = input.nextInt();
        input.nextLine();

        if(num < 1 || num > projectCount){
            System.out.println("wrong number.");
            return;
        }

    }

}
