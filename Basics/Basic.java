import java.io.*;
import java.util.*;

class Basic{
    private static Scanner sc = new Scanner(System.in);
    private static Logic lo = new Logic();
    private static Word wo = new Word();
    public static void main(String args[]){

        
        if(args.length == 0){
            printUsage();
            return;
        }
        
        String tag = args[0].toLowerCase();

        switch(tag){
            case "vote":
                runVote();
                break;
            case "senior":
                runSenior();
                break;
            default:
                printUsage();
                break;
        }

    }

    private static void runVote(){
        System.out.println(wo.render("Vote"));

        System.out.println("Eligible to Vote or Not\nEnter the Age:");
        int age = sc.nextInt();

        boolean eligible = lo.Vote(age);

        if(eligible) System.out.println("Right to Vote");
        else System.out.println("Not eligible to Vote");

    }
    private static void runSenior(){
        System.out.println(wo.render("Senior"));
        System.out.println("To Check Senior Citizen or Not\nEnter the Age: ");
        int age = sc.nextInt();
        System.out.println("Enter the gender male/m/M or female/f/F: ");
        String gender = sc.next();

        boolean eligible = lo.Senior(age,gender);

        if(eligible) System.out.println("Senior Citizen");
        else System.out.println("Not a Senior Citizen");

    }
    private static void printUsage() {
        System.out.println("Usage: java Basic <tag>");
        System.out.println("Available tags:");
        System.out.println("  vote");
        System.out.println("  senior");
    }
}