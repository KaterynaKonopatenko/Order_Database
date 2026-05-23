package org.example;
import dao.CustomerDAO;
import dao.OrderDAO;
import dao.ProductDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Main{
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("OrderDB");
        EntityManager em = emf.createEntityManager();

        CustomerDAO CustomerDAO = new CustomerDAO(em);
        OrderDAO OrderDAO = new OrderDAO(em);
        ProductDAO ProductDAO = new ProductDAO(em);

        Customer kate = new Customer("Kate", "kate@gmail.com","1234512345");
        Customer alex = new Customer("Alex","alex@gmail.com","21345678");
        
        CustomerDAO.add(kate);
        CustomerDAO.add(alex);

        Product phone = new Product("Phone",500.0,20);
        Product computer = new Product("Computer",100.0,30);
        ProductDAO.add(phone);
        ProductDAO.add(computer);

        OrderDAO.add(new Order(kate,phone,2, LocalDate.now()));
        OrderDAO.add(new Order(alex,computer,1,LocalDate.now()));

        System.out.println(CustomerDAO.findById(1));
        System.out.println(ProductDAO.find(1));
        System.out.println(OrderDAO.findById(1));

        em.close();
        emf.close();
    }
}
