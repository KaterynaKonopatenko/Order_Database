package dao;
import jakarta.persistence.EntityManager;
import org.example.Product;

public class ProductDAO {
    private EntityManager em;

    public ProductDAO(EntityManager em) {
        this.em = em;
    }

    public void add(Product product) {
        em.getTransaction().begin();
        em.persist(product);
        em.getTransaction().commit();
    }

    public Product find(int id) {
        return em.find(Product.class, id);
    }
}
