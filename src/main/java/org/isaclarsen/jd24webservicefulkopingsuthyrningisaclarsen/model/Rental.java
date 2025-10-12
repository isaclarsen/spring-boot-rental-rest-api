package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model;

import jakarta.persistence.*;

import java.util.Date;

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
    private Date startDate;

    @Column
    private Date endDate;

    @Column
    private Boolean isActive;

    public Rental(Integer id, User user, Item item, Date startDate, Date endDate, Boolean isActive) {
        this.id = id;
        this.user = user;
        this.item = item;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isActive = isActive;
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

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}
