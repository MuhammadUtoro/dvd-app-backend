package entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "app_user")
public class User extends PanacheEntityBase {
    public User() {
    }
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public Long user_id;
    public String username;
    public String user_email;
    public String password;
    @Enumerated(EnumType.STRING)
    public Role role;
}
