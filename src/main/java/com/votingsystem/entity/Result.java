package com.votingsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Result")
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "result_id")
    private Integer resultId;

    @ManyToOne
    @JoinColumn(name = "award_id", nullable = false)
    private AwardCategory awardCategory;

    @ManyToOne
    @JoinColumn(name = "nominee_id", nullable = false)
    private Nomination nominee;

    @Column(name = "total_votes")
    private Integer totalVotes = 0;

    public Result() {}

    public Result(AwardCategory awardCategory, Nomination nominee, Integer totalVotes) {
        this.awardCategory = awardCategory;
        this.nominee = nominee;
        this.totalVotes = totalVotes;
    }

    public Integer getResultId() { return resultId; }
    public void setResultId(Integer resultId) { this.resultId = resultId; }

    public AwardCategory getAwardCategory() { return awardCategory; }
    public void setAwardCategory(AwardCategory awardCategory) { this.awardCategory = awardCategory; }

    public Nomination getNominee() { return nominee; }
    public void setNominee(Nomination nominee) { this.nominee = nominee; }

    public Integer getTotalVotes() { return totalVotes; }
    public void setTotalVotes(Integer totalVotes) { this.totalVotes = totalVotes; }
}
