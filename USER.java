package com.project.fitness.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.web.servlet.handler.UserRoleAuthorizationInterceptor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class USER
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(unique = true)
    private String email;
    private String password;
    private String firstName;
    private String lastName;

    @Enumerated (EnumType.STRING)
    private UserRole role = UserRole.USER;

    @CreationTimestamp
    private LocalDateTime createAT;
    @UpdateTimestamp
    private LocalDateTime updateAT;

    @OneToMany(mappedBy = "user", cascade =CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    private List<Activity> activity = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade =CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    private List<Recommendation> recommendations = new ArrayList<>();

//    public USER(String email, String password, String firstName, String lastName,
//                LocalDateTime createAT, LocalDateTime updateAT,
//                List<Activity> activity, List<Recommendation> recommendations) {
//
//        this.email = email;
//        this.password = password;
//        this.firstName = firstName;
//        this.lastName = lastName;
//        this.createAT = createAT;
//        this.updateAT = updateAT;
//        this.activity = activity;
//        this.recommendations = recommendations;
//    }

}
