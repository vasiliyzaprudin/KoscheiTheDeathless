package com.mining.koscheithedeathless.design.devworkingpurpose.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "working_categories")
public class WorkingCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workingCategoryId;

    @Column(name = "working_category_name", nullable = false, unique = true, length = 100)
    private String workingCategoryName;

    @Column(name = "working_category_description", nullable = true, length = 200)
    private String workingCategoryDescription;
}