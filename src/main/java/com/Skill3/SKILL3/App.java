package com.Skill3.SKILL3;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert 8 Products
        session.save(new Product("Laptop", "Electronics", 75000, 10));
        session.save(new Product("Mobile", "Electronics", 30000, 20));
        session.save(new Product("TV", "Electronics", 50000, 5));
        session.save(new Product("Shoes", "Fashion", 2000, 50));
        session.save(new Product("Watch", "Fashion", 8000, 15));
        session.save(new Product("Bag", "Fashion", 1500, 40));
        session.save(new Product("Headphones", "Electronics", 2500, 25));
        session.save(new Product("Tablet", "Electronics", 35000, 8));

        tx.commit();

        // 🔹 Sorting (Ascending)
        System.out.println("\nSorted by Price ASC:");
        Query<Product> asc = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);
        asc.list().forEach(System.out::println);

        // 🔹 Sorting (Descending)
        System.out.println("\nSorted by Price DESC:");
        Query<Product> desc = session.createQuery(
                "FROM Product ORDER BY price DESC", Product.class);
        desc.list().forEach(System.out::println);

        // 🔹 Pagination (First 3)
        System.out.println("\nFirst 3 Products:");
        Query<Product> page1 = session.createQuery("FROM Product", Product.class);
        page1.setFirstResult(0);
        page1.setMaxResults(3);
        page1.list().forEach(System.out::println);

        // 🔹 Aggregate Count
        Query<Long> countQuery =
                session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);
        System.out.println("\nTotal Products: " + countQuery.uniqueResult());

        // 🔹 Min & Max Price
        Query<Object[]> minMax =
                session.createQuery("SELECT MIN(price), MAX(price) FROM Product",
                        Object[].class);
        Object[] result = minMax.uniqueResult();
        System.out.println("Minimum Price: " + result[0]);
        System.out.println("Maximum Price: " + result[1]);

        session.close();
    }
}
