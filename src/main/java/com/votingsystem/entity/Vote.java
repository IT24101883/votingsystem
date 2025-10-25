package com.votingsystem.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Vote")
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vote_id")
    private Integer voteId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "nominee_id", nullable = false)
    private Nomination nominee;

    @Column(name = "vote_time")
    private LocalDateTime voteTime = LocalDateTime.now();

    public Vote() {}

    public Vote(User user, Nomination nominee) {
        this.user = user;
        this.nominee = nominee;
    }

    public Integer getVoteId() { return voteId; }
    public void setVoteId(Integer voteId) { this.voteId = voteId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Nomination getNominee() { return nominee; }
    public void setNominee(Nomination nominee) { this.nominee = nominee; }

    public LocalDateTime getVoteTime() { return voteTime; }
    public void setVoteTime(LocalDateTime voteTime) { this.voteTime = voteTime; }
}
