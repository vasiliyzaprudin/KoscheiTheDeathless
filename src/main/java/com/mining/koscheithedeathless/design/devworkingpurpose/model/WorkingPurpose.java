package com.mining.koscheithedeathless.design.devworkingpurpose.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "working_purposes",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_working_purpose_category_name",
                columnNames = {"working_category_id", "working_purpose_name"}
        )
)
public class WorkingPurpose {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workingPurposeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "working_category_id", nullable = false)
    private WorkingCategory workingCategory;

    @Column(name = "working_purpose_name", nullable = false, length = 100)
    private String workingPurposeName;

    @Column(name = "working_purpose_description", nullable = true, length = 200)
    private String workingPurposeDescription;
}