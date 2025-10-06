/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inherithorse;
import java.util.Scanner;
/**
 *
 * @author lab_services_student
 */
public class InheritHorse {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        Horse hs = new Horse();
        
        RaceHorse rhs = new RaceHorse();
        
        // Prompt for the Regular Horse's details
        System.out.println("What's the horse's name?");
        hs.setName(sc.next());
        
        System.out.println("And what is the colour?");
        hs.setColour(sc.next());
        
        System.out.println("What about the birth year?");
        hs.setBirthYear(sc.nextInt());
        
        // Prompt for Race horse's details
        System.out.println("Race horse's name?");
        rhs.setName(sc.next());
        
        System.out.println("Enter the colour: ");
        rhs.setColour(sc.next());
        
        System.out.println("And the birth year: ");
        rhs.setBirthYear(sc.nextInt());
        
        System.out.println("How many races?");
        rhs.setNumRaces(sc.nextInt());
        
        // Display Horse's details
        System.out.println("Regular Horse's details:\nName: " + hs.getName() + "\nColour: " + hs.getColour() + "\nBirthYear: " + hs.getBirthYear());
        
        // Display details for the race horse
        System.out.println("Race Horse's details: \nName: " + rhs.getName() + "\nColour: " + rhs.getColour() + "\nBirthYear: " + rhs.getBirthYear() + "\nNumber of Races: " + rhs.getNumRaces());
    }
    
}
