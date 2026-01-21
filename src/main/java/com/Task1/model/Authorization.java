package com.Task1.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "authorization_task1", schema = "public")
public class Authorization {
    @Id
    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password")
    private String password;
}
