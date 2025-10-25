package com.votingsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Nominee")
public class Nomination {

    @Id
    @Column(name = "user_id")
    private Integer userId;

    @ManyToOne
    @JoinColumn(name = "award_id", nullable = false)
    private AwardCategory awardCategory;

    public Nomination() {}

    public Nomination(Integer userId, AwardCategory awardCategory) {
        this.userId = userId;
        this.awardCategory = awardCategory;
    }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public AwardCategory getAwardCategory() { return awardCategory; }
    public void setAwardCategory(AwardCategory awardCategory) { this.awardCategory = awardCategory; }
}
