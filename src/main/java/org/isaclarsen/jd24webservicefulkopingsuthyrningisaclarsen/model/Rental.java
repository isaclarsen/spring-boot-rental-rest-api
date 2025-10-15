package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model;

import jakarta.persistence.*;

import java.time.LocalDate;

//Attributerna klara, validera mer med annotations.
@Entity
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "itemId", nullable = false)
    private Item item;

    @Column
    private LocalDate startDate;

    @Column
    private LocalDate endDate;


    public Rental(Integer id, User user, Item item, LocalDate startDate, LocalDate endDate, Boolean isActive) {
        this.id = id;
        this.user = user;
        this.item = item;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Rental() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
