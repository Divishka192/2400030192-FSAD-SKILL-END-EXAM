package com.fsad.end.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class RestaurantDAO {

    public int insertRestaurant(Restaurant restaurant) {
        Session session = null;
        Transaction transaction = null;
        int id = 0;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            Object result = session.save(restaurant);
            id = (Integer) result;
            transaction.commit();
            System.out.println("Restaurant inserted successfully with ID: " + id);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error inserting restaurant: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return id;
    }

    public int updateRestaurantStatusById(int id, String status) {
        Session session = null;
        Transaction transaction = null;
        int updatedCount = 0;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            String hqlQuery = "UPDATE Restaurant r SET r.status = ?1 WHERE r.id = ?2";
            updatedCount = session.createQuery(hqlQuery)
                    .setParameter(1, status)
                    .setParameter(2, id)
                    .executeUpdate();
            transaction.commit();
            System.out.println("Restaurant status updated successfully. Records updated: " + updatedCount);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating restaurant status: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return updatedCount;
    }

    public List<Restaurant> getAllRestaurants() {
        Session session = null;
        List<Restaurant> restaurants = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            String hqlQuery = "FROM Restaurant r";
            restaurants = session.createQuery(hqlQuery, Restaurant.class).list();
            System.out.println("Retrieved " + restaurants.size() + " restaurants from database");
        } catch (Exception e) {
            System.err.println("Error fetching restaurants: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return restaurants;
    }
}
