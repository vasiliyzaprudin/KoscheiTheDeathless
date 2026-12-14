package com.mining.koscheithedeathless.design.devworkingpurpose.model;

import com.mining.koscheithedeathless.organization.model.Organization;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "mine_working_purpose_schemes")
public class MineWorkingPurposeScheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mineWorkingPurposeSchemeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @Column(name = "mine_working_purpose_scheme_code", nullable = false, length = 50)
    private String mineWorkingPurposeSchemeCode;

    @Column(name = "mine_working_purpose_scheme_description", columnDefinition = "TEXT")
    private String mineWorkingPurposeSchemeDescription;

    @OneToMany(mappedBy = "scheme", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MineWorkingPurpose> purposes;
}