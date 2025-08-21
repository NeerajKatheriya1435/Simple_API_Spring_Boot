package com.center.project.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity
@Data // Lombok: generates getters, setters, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    // One category has many products
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval =true)
    private List<Product> products;
}
