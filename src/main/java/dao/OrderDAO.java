package dao;
import jakarta.persistence.EntityManager;
import org.example.Order;

public class OrderDAO {
    private EntityManager em;

    public OrderDAO(EntityManager em) {
        this.em = em;
    }

    public void add(Order order) {
        em.getTransaction().begin();
        em.persist(order);
        em.getTransaction().commit();
    }

    public Order findById(int id) {
        return em.find(Order.class, id);
    }
}
