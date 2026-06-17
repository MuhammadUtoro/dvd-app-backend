package entity;

import java.time.Year;
import java.util.HashSet;
import java.util.Set;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Film extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long film_id;

    @Column(name = "title")
    public String title;

    @Column(name = "description")
    public String description;

    @Column(name = "release_year")
    public Year release_year;

    // Since one Film will only hold one Language but
    // one Language can be on multiple films
    // then we should build many to one relationship from the Film perspective
    @ManyToOne
    @JoinColumn(name = "language_id", nullable = false)
    public Language language;

    // Using ManyToMany with Actor entity
    @ManyToMany(mappedBy = "films")
    public Set<Actor> actors = new HashSet<>();
}
