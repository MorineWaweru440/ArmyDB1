import dao.SoldierDAO;
import models.Soldier;
import java.util.Scanner;

public class Main {
     public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        SoldierDAO dao = new SoldierDAO();

        System.out.println("=== Add New Soldier ===");

        System.out.print("Enter Soldier Name: ");
        String name = keyboard.nextLine();

        System.out.print("Enter Rank: ");
        String rank = keyboard.nextLine();

        System.out.print("Enter Unit ID: ");
        int unitId = keyboard.nextInt();

        System.out.print("Enter Years of Service: ");
        int years = keyboard.nextInt();

        // Create Soldier object
        Soldier soldier = new Soldier(name, rank, unitId, years);

        // Save to database
        dao.addSoldier(soldier);

        System.out.println("Soldier added to the database successfully!");
        keyboard.close();
    }
}
