package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model;

import jakarta.persistence.*;

import java.util.Date;


//Attributerna klara, validera mer med annotations.
@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String name;

    @Column
    private String category;

    @Column
    private Integer pricePerDay;

    @Column
    private Boolean available;

    @Column(name = "item_condition")
    @Enumerated(EnumType.STRING)
    private Condition condition;

    @Column
    private Integer totalRentCount;

    @Column
    private Date lastRentedDate;

    public Item(Integer id, String name, String category, Integer pricePerDay, Boolean available, Condition condition, Integer totalRentCount, Date lastRentedDate) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.pricePerDay = pricePerDay;
        this.available = available;
        this.condition = condition;
        this.totalRentCount = totalRentCount;
        this.lastRentedDate = lastRentedDate;
    }

    public Item() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(Integer pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public Condition getCondition() {
        return condition;
    }

    public void setCondition(Condition condition) {
        this.condition = condition;
    }

    public Integer getTotalRentCount() {
        return totalRentCount;
    }

    public void setTotalRentCount(Integer totalRentCount) {
        this.totalRentCount = totalRentCount;
    }

    public Date getLastRentedDate() {
        return lastRentedDate;
    }

    public void setLastRentedDate(Date lastRentedDate) {
        this.lastRentedDate = lastRentedDate;
    }
}
