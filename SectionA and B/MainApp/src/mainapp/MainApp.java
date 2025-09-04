/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainapp;

/**
 *
 * @author lab_services_student
 */
import java.util.ArrayList;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Series series = new Series();

        while (true) {
            System.out.println("\nLATEST SERIES -2025");
            System.out.println("*************************************************************");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String start = sc.nextLine();
            if (!start.equals("1")) {
                series.ExitSeriesApplication();
            }

            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");

            String choice = sc.nextLine();
            switch (choice) {
                case "1": series.CaptureSeries(); break;
                case "2": series.SearchSeries(); break;
                case "3": series.UpdateSeries(); break;
                case "4": series.DeleteSeries(); break;
                case "5": series.SeriesReport(); break;
                case "6": series.ExitSeriesApplication(); break;
                default: System.out.println("Invalid option!"); break;
            }
        }
    }
}

