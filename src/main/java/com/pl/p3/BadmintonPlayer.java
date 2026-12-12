package com.pl.p3;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * JPA entity representing a ranked badminton player.
 */
@Entity
@Table(name = "badminton_players")
public class BadmintonPlayer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer rank;

    @Column(nullable = false)
    private Integer points;

    @Column(nullable = false)
    private Integer tournaments;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String nationality;

    public BadmintonPlayer() {
    }

    public BadmintonPlayer(Integer rank, Integer points, Integer tournaments, String name, String nationality) {
        this.rank = rank;
        this.points = points;
        this.tournaments = tournaments;
        this.name = name;
        this.nationality = nationality;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }

    public Integer getTournaments() {
        return tournaments;
    }

    public void setTournaments(Integer tournaments) {
        this.tournaments = tournaments;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
}
