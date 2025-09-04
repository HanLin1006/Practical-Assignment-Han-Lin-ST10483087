/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainapp;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Series {
    
    // inside Series class
public SeriesModel findSeriesById(String id) {
    for (SeriesModel s : seriesList) {
        if (s.SeriesId.equals(id)) return s;
    }
    return null;
}

public void addSeriesForTest(SeriesModel s) {
    seriesList.add(s);
}

public void updateSeriesForTest(String id, String name, int age, int episodes) {
    for (SeriesModel s : seriesList) {
        if (s.SeriesId.equals(id)) {
            s.SeriesName = name;
            s.SeriesAge = age;
            s.SeriesNumberOfEpisodes = episodes;
        }
    }
}

public boolean deleteSeriesForTest(String id) {
    return seriesList.removeIf(s -> s.SeriesId.equals(id));
}

public boolean isValidAge(int age) {
    return age >= 2 && age <= 18;
}

    
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("******************************************");

        SeriesModel s = new SeriesModel();
        System.out.print("Enter the series id: ");
        s.SeriesId = sc.nextLine();

        System.out.print("Enter the series name: ");
        s.SeriesName = sc.nextLine();

        // Validate age
        int age = -1;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String input = sc.nextLine();
            try {
                age = Integer.parseInt(input);
                if (age >= 2 && age <= 18) {
                    break;
                } else {
                    System.out.println("You have entered a incorrect series");
                    System.out.print("Please re-enter the series age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }
        s.SeriesAge = age;

        System.out.print("Enter the number of episodes for " + s.SeriesName + ": ");
        s.SeriesNumberOfEpisodes = Integer.parseInt(sc.nextLine());

        seriesList.add(s);
        System.out.println("Series processed successfully!!!");
    
    
        
        
    }

    public void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = sc.nextLine();
        boolean found = false;

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.println("-----------------------------------------------");
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                System.out.println("-----------------------------------------------");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("----------------------------------------------------");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("----------------------------------------------------");
        }
    }

    public void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = sc.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                s.SeriesName = sc.nextLine();

                System.out.print("Enter the age restriction: ");
                s.SeriesAge = Integer.parseInt(sc.nextLine());

                System.out.print("Enter the number of episodes: ");
                s.SeriesNumberOfEpisodes = Integer.parseInt(sc.nextLine());

                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series with ID " + id + " not found!");
    }

    public void DeleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = sc.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.println("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete.");
                String confirm = sc.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);
                    System.out.println("-------------------------------------------------------------------------------------");
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                    System.out.println("-------------------------------------------------------------------------------------");
                }
                return;
            }
        }
        System.out.println("Series with ID " + id + " not found!");
    }

    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available to display.");
            return;
        }
        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + count++);
            System.out.println("-------------------------------------------------------------------------------");
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("-------------------------------------------------------------------------------");
        }
    }

    public void ExitSeriesApplication() {
        System.out.println("Exiting application... Goodbye!");
        System.exit(0);
    }
}
