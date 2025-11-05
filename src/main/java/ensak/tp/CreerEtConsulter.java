package ensak.tp;

import ensak.tp.model.*;
import jakarta.persistence.*;

public class CreerEtConsulter {
    
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tp4PU");
        EntityManager em = emf.createEntityManager();
        
        try {
            // 1. Créer les données
            creerDonnees(em);
            
            // 2. Laisser la base ouverte pour consultation
            System.out.println("✅ Données créées avec succès!");
            System.out.println("🌐 Base de données prête pour consultation H2");
            System.out.println("📊 Tables créées: BOOK, PUBLISHER, CATEGORY, REVIEW, BOOK_CATEGORY");
            System.out.println("⏸️ Appuyez sur Entrée pour fermer...");
            System.in.read();
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    
    private static void creerDonnees(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        // Créer les données comme dans Partie1
        Publisher publisher = new Publisher("Éditions ENI", "France");
        em.persist(publisher);
        
        Category cat1 = new Category("Programmation");
        Category cat2 = new Category("Java");
        em.persist(cat1);
        em.persist(cat2);
        
        Book book = new Book("JPA Avancé", "Jean Dupont", 45.99);
        book.setPublisher(publisher);
        book.addCategory(cat1);
        book.addCategory(cat2);
        em.persist(book);
        
        Review review1 = new Review("Excellent livre!", 5);
        Review review2 = new Review("Très instructif", 4);
        book.addReview(review1);
        book.addReview(review2);
        em.persist(review1);
        em.persist(review2);
        
        tx.commit();
    }
}