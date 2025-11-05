package ensak.tp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "publisher")
public class Publisher {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String country;

    @OneToMany(mappedBy = "publisher", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books = new ArrayList<>();

    public Publisher() {}
    
    public Publisher(String name, String country) { 
        this.name = name;
        this.country = country;
    }

    public Long getId() { return id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public List<Book> getBooks() { return books; }
    
    public void addBook(Book b) { 
        books.add(b); 
        b.setPublisher(this); 
    }
    
    public void removeBook(Book b) { 
        books.remove(b); 
        b.setPublisher(null); 
    }
    
    @Override 
    public String toString() { 
        return "Publisher{" + id + ", " + name + ", " + country + '}'; 
    }
}