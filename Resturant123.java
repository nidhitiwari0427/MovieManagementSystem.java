package com.cart.ResturantManagement;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class DishNotFoundException extends Exception {
    public DishNotFoundException(String message) {
        super(message);
    }
}

class DuplicateDishException extends Exception {
    public DuplicateDishException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class Dish {
    int dishId;
    String dishName;
    String category;
    double price;

    Dish(int dishId, String dishName, String category, double price) {
        this.dishId = dishId;
        this.dishName = dishName;
        this.category = category;
        this.price = price;
    }

    void display() {
        System.out.println("Dish ID: " + dishId);
        System.out.println("Dish Name: " + dishName);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("------------------------");
    }
}

public class Resturant123 {
    static HashMap<Integer, Dish> menu = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addDish() throws DuplicateDishException, InvalidPriceException {
        System.out.print("Enter Dish ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (menu.containsKey(id)) {
            throw new DuplicateDishException("Dish ID already exists!");
        }

        System.out.print("Enter Dish Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Category: ");
        String category = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException("Price must be greater than zero!");
        }

        Dish dish = new Dish(id, name, category, price);
        menu.put(id, dish);
        System.out.println("Dish added successfully!");
    }

    static void displayMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu is empty!");
            return;
        }
        for (Map.Entry<Integer, Dish> entry : menu.entrySet()) {
            entry.getValue().display();
        }
    }

    static void searchDish() throws DishNotFoundException {
        System.out.print("Enter Dish ID: ");
        int id = sc.nextInt();
        if (!menu.containsKey(id)) {
            throw new DishNotFoundException("Dish not found!");
        }
        menu.get(id).display();
    }

    static void updateDish() throws DishNotFoundException, InvalidPriceException {
        System.out.print("Enter Dish ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (!menu.containsKey(id)) {
            throw new DishNotFoundException("Dish not found!");
        }
        Dish dish = menu.get(id);
        System.out.print("Enter New Dish Name: ");
        dish.dishName = sc.nextLine();
        System.out.print("Enter New Category: ");
        dish.category = sc.nextLine();
        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();
        if (price <= 0) {
            throw new InvalidPriceException("Invalid price!");
        }
        dish.price = price;
        System.out.println("Dish updated successfully!");
    }

    static void deleteDish() throws DishNotFoundException {
        System.out.print("Enter Dish ID: ");
        int id = sc.nextInt();
        if (!menu.containsKey(id)) {
            throw new DishNotFoundException("Dish not found!");
        }
        menu.remove(id);
        System.out.println("Dish deleted successfully!");
    }

    static void searchByCategory() {
        sc.nextLine();
        System.out.print("Enter Category: ");
        String category = sc.nextLine();
        boolean found = false;
        for (Dish dish : menu.values()) {
            if (dish.category.equalsIgnoreCase(category)) {
                dish.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No dishes found in this category!");
        }
    }

    public static void main(String[] args) {
        int choice = 0;
        do {
            try {
                System.out.println("\n===== RESTAURANT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Dish");
                System.out.println("2. Display Menu");
                System.out.println("3. Search Dish");
                System.out.println("4. Update Dish");
                System.out.println("5. Delete Dish");
                System.out.println("6. Search By Category");
                System.out.println("7. Exit");
                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1: addDish(); break;
                    case 2: displayMenu(); break;
                    case 3: searchDish(); break;
                    case 4: updateDish(); break;
                    case 5: deleteDish(); break;
                    case 6: searchByCategory(); break;
                    case 7: System.out.println("Thank you!"); break;
                    default: System.out.println("Invalid choice!");
                }
            } catch (DishNotFoundException | DuplicateDishException | InvalidPriceException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Please enter valid input!");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        } while (choice != 7);
        sc.close();
    }
}