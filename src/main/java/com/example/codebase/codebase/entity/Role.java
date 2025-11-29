package com.example.codebase.codebase.entity;

import java.util.Set;

import jakarta.persistence.*;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Roles")
@Data
public class Role {
    @Id
    @Column(name = "role_name")
    String name;
    String description;

    @ManyToMany
    Set<Permission> permissions;
}
