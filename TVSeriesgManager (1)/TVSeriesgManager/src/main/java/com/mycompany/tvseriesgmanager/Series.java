/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesgmanager;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    private void printBox(String message) {
        String border = new String(new char[message.length() + 4]).replace("\0", "*");
        System.out.println(border);
        System.out.println("* " + message + " *");
        System.out.println(border);
    }

    public void CaptureSeries() {
        printBox("CAPTURE A NEW SERIES");
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine();
        int age;
        while (true) {
            System.out.print("Enter Age Restriction (2 - 18): ");
            String ageInput = scanner.nextLine();
            try {
                age = Integer.parseInt(ageInput);
                if (age >= 2 && age <= 18) break;
                else System.out.println("Invalid age! Must be between 2 and 18.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Numbers only.");
            }
        }
        int episodes;
        while (true) {
            System.out.print("Enter Number of Episodes: ");
            String epInput = scanner.nextLine();
            try {
                episodes = Integer.parseInt(epInput);
                if (episodes > 0) break;
                else System.out.println("Invalid! Must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Numbers only.");
            }
        }
        seriesList.add(new SeriesModel(id, name, age, episodes));
        printBox("Series successfully saved!");
    }

    public void SearchSeries() {
        printBox("SEARCH FOR A SERIES");
        System.out.print("Enter Series ID to search: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("\n=== SERIES FOUND ===");
                System.out.println(s);
                return;
            }
        }
        System.out.println("\nNo series found with ID: " + id);
    }

    public void UpdateSeries() {
        printBox("UPDATE SERIES");
        System.out.print("Enter Series ID to update: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter new Series Name: ");
                s.SeriesName = scanner.nextLine();
                int age;
                while (true) {
                    System.out.print("Enter new Age Restriction (2 - 18): ");
                    String ageInput = scanner.nextLine();
                    try {
                        age = Integer.parseInt(ageInput);
                        if (age >= 2 && age <= 18) break;
                        else System.out.println("Invalid age! Must be between 2 and 18.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Numbers only.");
                    }
                }
                s.SeriesAge = age;
                int episodes;
                while (true) {
                    System.out.print("Enter new Number of Episodes: ");
                    String epInput = scanner.nextLine();
                    try {
                        episodes = Integer.parseInt(epInput);
                        if (episodes > 0) break;
                        else System.out.println("Invalid! Must be greater than 0.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Numbers only.");
                    }
                }
                s.SeriesNumberOfEpisodes = episodes;
                printBox("Series updated successfully!");
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    public void DeleteSeries() {
        printBox("DELETE SERIES");
        System.out.print("Enter Series ID to delete: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this series? (Y/N): ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("Y")) {
                    seriesList.remove(s);
                    printBox("Series deleted successfully!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    public void SeriesReport() {
        printBox("LATEST SERIES REPORT - 2025");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (SeriesModel s : seriesList) {
                System.out.println(s);
                System.out.println("-----------------------------");
            }
        }
    }

    public void ExitSeriesApplication() {
        printBox("EXITING APPLICATION");
        System.exit(0);
    }

    public void addSeries(SeriesModel series) {
        seriesList.add(series);
    }

    public SeriesModel searchSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean updateSeriesById(String id, String newName, int newAge, int newEpisodes) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                s.SeriesName = newName;
                s.SeriesAge = newAge;
                s.SeriesNumberOfEpisodes = newEpisodes;
                return true;
            }
        }
        return false;
    }

    public boolean deleteSeriesById(String id) {
        return seriesList.removeIf(s -> s.SeriesId.equalsIgnoreCase(id));
    }

    public boolean isValidAge(int age) {
        return age >= 2 && age <= 18;
    }
}
