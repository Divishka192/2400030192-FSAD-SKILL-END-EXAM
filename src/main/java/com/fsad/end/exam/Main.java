package com.fsad.end.exam;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  FSAD End Exam - Hibernate ORM Demo");
        System.out.println("========================================\n");

        try {
           
            RestaurantDAO restaurantDAO = new RestaurantDAO();

           
            System.out.println("\n--- Step 1: Inserting Restaurant Records ---");
            
          
            Restaurant restaurant1 = new Restaurant(
                    "Taj Mahal Restaurant",           
                    LocalDate.of(2020, 5, 15),       
                    "Active",                         
                    4.8,                             
                    "Mumbai, India"                   
            );
            
            Restaurant restaurant2 = new Restaurant(
                    "The Spice Route",
                    LocalDate.of(2019, 3, 20),
                    "Active",
                    4.5,
                    "Delhi, India"
            );
            
            Restaurant restaurant3 = new Restaurant(
                    "Curry Palace",
                    LocalDate.of(2021, 8, 10),
                    "Upcoming",
                    4.2,
                    "Bangalore, India"
            );

            int id1 = restaurantDAO.insertRestaurant(restaurant1);
            int id2 = restaurantDAO.insertRestaurant(restaurant2);
            int id3 = restaurantDAO.insertRestaurant(restaurant3);

            System.out.println("\n--- Step 2: Updating Restaurant Status using HQL ---");
            
            System.out.println("Updating restaurant ID " + id1 + " status to 'Closed'...");
            restaurantDAO.updateRestaurantStatusById(id1, "Closed");
            
            System.out.println("Updating restaurant ID " + id3 + " status to 'Active'...");
            restaurantDAO.updateRestaurantStatusById(id3, "Active");

            System.out.println("\n--- Step 3: Fetching All Restaurants using HQL ---");
            
            List<Restaurant> restaurants = restaurantDAO.getAllRestaurants();
            
            if (restaurants != null && !restaurants.isEmpty()) {
                System.out.println("\nAll Restaurants in Database:");
                System.out.println("============================");
                
                for (Restaurant restaurant : restaurants) {
                    System.out.println(restaurant);
                    System.out.println("---");
                }
            } else {
                System.out.println("No restaurants found in database!");
            }

            System.out.println("\n========================================");
            System.out.println("  Application Completed Successfully!");
            System.out.println("========================================");
            System.out.println("Operations performed:");
            System.out.println("1. ✓ Inserted 3 restaurants");
            System.out.println("2. ✓ Updated status of 2 restaurants using HQL");
            System.out.println("3. ✓ Retrieved and displayed all restaurants");

        } catch (Exception e) {
            System.err.println("\n✗ An error occurred during application execution!");
            e.printStackTrace();
        } finally {
            HibernateUtil.closeSessionFactory();
            System.out.println("\n✓ Application terminated successfully!");
        }
    }
}
