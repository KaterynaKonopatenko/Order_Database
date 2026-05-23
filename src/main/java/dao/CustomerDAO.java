package dao;
import jakarta.persistence.EntityManager;
import org.example.Customer;

public class CustomerDAO {
    private EntityManager em;

    public CustomerDAO(EntityManager em) {
        this.em = em;
    }

    public void add(Customer customer) {
        em.getTransaction().begin();
        em.persist(customer);
        em.getTransaction().commit();
    }

    public Customer findById(int id) {
        return em.find(Customer.class, id);
    }
}
