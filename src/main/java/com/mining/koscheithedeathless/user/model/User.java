package com.mining.koscheithedeathless.user.model;

import com.mining.koscheithedeathless.role.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mining.koscheithedeathless.mine.model.Mine;
import java.util.Set;
import java.util.HashSet;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String surname;

    @Column(nullable = false, length = 100)
    private String patronymic;

    @Column(nullable = false, length = 150)
    private String userEmail;

    @JsonIgnore
    @Column(nullable = false)
    private String password;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mineId")
    private Mine mine;

    @Column(nullable = false)
    private boolean enabled;

    public User() {}

}