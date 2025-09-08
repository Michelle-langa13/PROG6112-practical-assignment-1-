/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.streamingapp;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.function.BooleanSupplier;

public class Series {
    // The ArrayList needs to be available to all methods, so we make it an attribute
    private final ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private boolean running = true;

    // Main method that runs the application
    public void runApplication() {
        try (scanner) {
            System.out.println("LATEST SERIES - 2025");
            System.out.println("*****************************************");
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            
            String initialChoice = scanner.nextLine();
            if (!initialChoice.equals("1")) {
                ExitSeriesApplication();
            }
            
            while (running) {
                displayMenu();
            }
        }
    }

    // Display the main menu and handle user choice
    private void displayMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application");
        System.out.print("Your choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        switch (choice) {
            case 1 -> CaptureSeries();
            case 2 -> SearchSeries();
            case 3 -> UpdateSeries();
            case 4 -> DeleteSeries();
            case 5 -> SeriesReport();
            case 6 -> ExitSeriesApplication();
            default -> System.out.println("Invalid option. Please try again.");
        }
    }

    // Q1.10 Method: Capture a new series
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*********************************");

        SeriesModel newSeries = new SeriesModel();
        boolean idIsDuplicate;

        do {
            idIsDuplicate = false;
            System.out.print("Enter the series id: ");
            newSeries.seriesId = scanner.nextLine();

            for (SeriesModel s : seriesList) {
                if (s.seriesId.equals(newSeries.seriesId)) {
                    System.out.println("ID " + newSeries.seriesId + " already exists! Please use a different ID.");
                    idIsDuplicate = true;
                    break;
                }
            }
        } while (idIsDuplicate);

        System.out.print("Enter the series name: ");
        newSeries.seriesName = scanner.nextLine();

        boolean validAge = false;
        do {
            System.out.print("Enter the series age restriction: ");
            String ageInput = scanner.nextLine();

            try {
                int ageValue = Integer.parseInt(ageInput);
                if (ageValue >= 2 && ageValue <= 18) {
                    validAge = true;
                    newSeries.seriesAge = ageInput;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age>> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age>> ");
            }
        } while (!validAge);

        System.out.print("Enter the number of episodes for " + newSeries.seriesName + ": ");
        newSeries.seriesNumberOfEpisodes = scanner.nextLine();

        seriesList.add(newSeries);
        System.out.println("Series processed successfully!!!");
        promptReturnToMenu();
    }

    // Q1.10 Method: Search for a series
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String searchId = scanner.nextLine();

        boolean found = false;
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(searchId)) {
                found = true;
                System.out.println("-------------------------------------------");
                System.out.println("SERIES ID: " + s.seriesId);
                System.out.println("SERIES NAME: " + s.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.seriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + s.seriesNumberOfEpisodes);
                System.out.println("-------------------------------------------");
                break;
            }
        }

        if (!found) {
            System.out.println("----------------------------------------------");
            System.out.println("Series with Series Id: " + searchId + " was not found!");
            System.out.println("----------------------------------------------");
        }
        promptReturnToMenu();
    }

    // Q1.10 Method: Update series age restriction
    @SuppressWarnings("null")
    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String updateId = scanner.nextLine();

        boolean foundToUpdate = false;
        SeriesModel seriesToUpdate = null;

        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(updateId)) {
                foundToUpdate = true;
                seriesToUpdate = s;
                break;
            }
        }

        if (foundToUpdate) {
            System.out.println("Series found: " + seriesToUpdate.seriesName);
            
            boolean validNewAge = false;
            String newAgeValue = "";
            
            do {
                System.out.print("Enter the new age restriction: ");
                newAgeValue = scanner.nextLine();

                try {
                    int ageValue = Integer.parseInt(newAgeValue);
                    if (ageValue >= 2 && ageValue <= 18) {
                        validNewAge = true;
                    } else {
                        System.out.println("You have entered an incorrect series age!!!");
                        System.out.print("Please re-enter the series age>> ");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age>> ");
                }
            } while (!validNewAge);

            seriesToUpdate.seriesAge = newAgeValue;
            System.out.println("Age restriction updated successfully to: " + newAgeValue);

        } else {
            System.out.println("----------------------------------------------");
            System.out.println("Series with Series Id: " + updateId + " was not found! Cannot update.");
            System.out.println("----------------------------------------------");
        }
        promptReturnToMenu();
    }

    // Q1.10 Method: Delete a series
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String deleteId = scanner.nextLine();

        boolean foundToDelete = false;
        SeriesModel seriesToDelete = null;

        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(deleteId)) {
                foundToDelete = true;
                seriesToDelete = s;
                break;
            }
        }

        if (foundToDelete) {
            System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                seriesList.remove(seriesToDelete);
                System.out.println("----------------------------------------------");
                System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
                System.out.println("----------------------------------------------");
            } else {
                System.out.println("Delete operation cancelled.");
            }

        } else {
            System.out.println("----------------------------------------------");
            System.out.println("Series with Series Id: " + deleteId + " was not found! Cannot delete.");
            System.out.println("----------------------------------------------");
        }
        promptReturnToMenu();
    }

    // Q1.10 Method: Print series report
    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("-----------------------------------------");
            System.out.println("No series data available to display.");
            System.out.println("-----------------------------------------");
        } else {
            int seriesNumber = 1;
            for (SeriesModel s : seriesList) {
                System.out.println("Series " + seriesNumber);
                System.out.println("-----------------------------------------");
                System.out.println("SERIES ID: " + s.seriesId);
                System.out.println("SERIES NAME: " + s.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.seriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.seriesNumberOfEpisodes);
                System.out.println("-----------------------------------------");
                seriesNumber++;
            }
        }
        promptReturnToMenu();
    }

    // Q1.10 Method: Exit application
    public void ExitSeriesApplication() {
        System.out.println("Exiting application. Thank you for using our service!");
        running = false;
    }

    // Helper method to prompt returning to menu
    private void promptReturnToMenu() {
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            ExitSeriesApplication();
        }
    }


    SeriesModel searchSeries(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String updateSeries(String string, String string0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String deleteSeries(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    short getSeriesList() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    BooleanSupplier validateAgeRestriction(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
