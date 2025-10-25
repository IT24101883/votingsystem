package com.votingsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "AwardCategory")
public class AwardCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "award_id")
    private Integer awardId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    public AwardCategory() {}

    public AwardCategory(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Integer getAwardId() { return awardId; }
    public void setAwardId(Integer awardId) { this.awardId = awardId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
