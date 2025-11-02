package com.wigellrental;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        MemberRegistry memberRegistry = new MemberRegistry();
        Inventory inventory = new Inventory();
        RentalService rentalService = new RentalService(inventory, memberRegistry);
        MembershipService membershipService = new MembershipService(memberRegistry);

        boolean running = true;

        while (running) {
            System.out.println("\nVälkommen till Wigells uthyrningssystem!");
            System.out.println("1. Hantera medlemmar");
            System.out.println("2. Hantera inventarie");
            System.out.println("3. Hantera uthyrning");
            System.out.println("4. Visa intäkter");
            System.out.println("0. Avsluta");
            System.out.print("Välj alternativ: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> memberMenu(memberRegistry);
                case 2 -> inventoryMenu(inventory);
                case 3 -> rentalMenu(rentalService, memberRegistry, inventory);
                case 4 -> System.out.println("Totala intäkter: " + rentalService.calculateTotalIncome() + " kr");
                case 0 -> {
                    System.out.println("Avslutar programmet");
                    running = false;
                }
                default -> System.out.println("Felaktigt val, försök igen.");
            }
        }
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Ange ett giltigt heltal: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }


    private static void memberMenu(MemberRegistry memberRegistry) {
        boolean back = false;
        while (!back) {
            System.out.println("\nMedlemsmeny");
            System.out.println("1. Lägg till medlem");
            System.out.println("2. Sök medlem");
            System.out.println("3. Ändra medlem");
            System.out.println("4. Lista alla medlemmar");
            System.out.println("0. Tillbaka");
            System.out.print("Välj: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> {
                    System.out.print("Ange medlems-ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Ange namn: ");
                    String name = scanner.nextLine();
                    System.out.print("Ange level (Standard/Student/Senior): ");
                    String level = scanner.nextLine();
                    Member newMember = new Member(id, name, level);
                    memberRegistry.addMember(newMember);
                }
                case 2 -> {
                    System.out.print("Ange namn att söka efter: ");
                    String searchName = scanner.nextLine();
                    Member found = memberRegistry.findMemberByName(searchName);
                    if (found != null) {
                        System.out.println("Hittad: " + found);
                    } else {
                        System.out.println("Ingen medlem med det namnet hittades.");
                    }
                }
                case 3 -> {
                    System.out.print("Ange medlems-ID att ändra: ");
                    String id = scanner.nextLine();
                    System.out.print("Nytt namn: ");
                    String newName = scanner.nextLine();
                    System.out.print("Ny level (Standard/Student/Senior): ");
                    String newLevel = scanner.nextLine();
                    memberRegistry.updateMember(id, newName, newLevel);
                }
                case 4 -> memberRegistry.listAllMembers();
                case 0 -> back = true;
                default -> System.out.println("Felaktigt val.");
            }
        }
    }


    private static void inventoryMenu(Inventory inventory) {
        boolean back = false;
        while (!back) {
            System.out.println("\nInventariemeny");
            System.out.println("1. Lista tillgängliga objekt");
            System.out.println("2. Filtrera objekt (vehicle/appliance)");
            System.out.println("3. Lista alla objekt");
            System.out.println("4. Lägg till nytt objekt");
            System.out.println("0. Tillbaka");
            System.out.print("Välj: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> inventory.listAvailableItems();
                case 2 -> {
                    System.out.print("Ange typ (vehicle/appliance): ");
                    String type = scanner.nextLine();
                    inventory.filterByType(type);
                }
                case 3 -> inventory.listAllItems();
                case 4 -> {
                    System.out.print("Vill du lägga till (1) Fordon eller (2) Tillbehör? ");
                    int typeChoice = getIntInput();

                    System.out.print("Ange ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Ange namn/titel: ");
                    String name = scanner.nextLine();
                    System.out.print("Ange pris per dag: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine(); // rensa newline

                    if (typeChoice == 1) {
                        System.out.print("Ange märke: ");
                        String brand = scanner.nextLine();
                        System.out.print("Ange modell: ");
                        String model = scanner.nextLine();
                        System.out.print("Ange bränsletyp: ");
                        String fuelType = scanner.nextLine();
                        Vehicle v = new Vehicle(id, name, price, brand, model, fuelType);
                        inventory.addItem(v);
                    } else if (typeChoice == 2) {
                        System.out.print("Ange kategori: ");
                        String category = scanner.nextLine();
                        System.out.print("Ange märke: ");
                        String brand = scanner.nextLine();
                        System.out.print("Ange beskrivning: ");
                        String description = scanner.nextLine();
                        Appliance a = new Appliance(id, name, price, category, brand, description);
                        inventory.addItem(a);
                    } else {
                        System.out.println("Ogiltigt val");
                    }
                }
                case 0 -> back = true;
                default -> System.out.println("Felaktigt val.");
            }
        }
    }

    private static void rentalMenu(RentalService rentalService, MemberRegistry memberRegistry, Inventory inventory) {
        boolean back = false;
        while (!back) {
            System.out.println("\nUthyrningsmeny");
            System.out.println("1. Boka uthyrning");
            System.out.println("2. Avsluta uthyrning");
            System.out.println("3. Lista aktiva uthyrningar");
            System.out.println("4. Summera totala intäkter");
            System.out.println("0. Tillbaka");
            System.out.print("Välj: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> {
                    System.out.print("Ange medlems-ID: ");
                    String memberId = scanner.nextLine();
                    Member member = memberRegistry.getMemberById(memberId);
                    if (member == null) {
                        System.out.println("Ingen medlem med ID " + memberId);
                        break;
                    }

                    System.out.print("Ange objekt-ID: ");
                    String itemId = scanner.nextLine();
                    Item item = inventory.getItem(itemId);
                    if (item == null) {
                        System.out.println("Inget objekt med ID " + itemId);
                        break;
                    }

                    if (!item.isAvailable()) {
                        System.out.println("Objektet är redan uthyrt.");
                        break;
                    }

                    System.out.print("Antal dagar att hyra: ");
                    int days = getIntInput();

                    rentalService.createRental(member, item, days);
                    System.out.println("Uthyrning skapad för " + member.getName() + " → " + item.getName());
                }
                case 2 -> {
                    System.out.print("Ange objekt-ID att avsluta: ");
                    String itemId = scanner.nextLine();
                    boolean success = rentalService.returnItem(itemId);
                    if (success) {
                        System.out.println("Uthyrning avslutad för objekt " + itemId);
                    }
                }
                case 3 -> rentalService.listActiveRentals();
                case 4 -> {
                    double income = rentalService.calculateTotalIncome();
                    System.out.println("Totala intäkter: " + income + " kr");
                }
                case 0 -> back = true;
                default -> System.out.println("Felaktigt val.");
            }
        }
    }
}