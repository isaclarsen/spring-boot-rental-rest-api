package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Date;


//Attributerna klara, validera mer med annotations.
@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    @NotBlank(message = "Name can't be blank")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @Column(nullable = false)
    @NotBlank(message = "Category can't be blank")
    @Size(min = 2, max = 50, message = "Category must be between 2 and 50 characters")
    private String category;

    @Column(nullable = false)
    @Min(value = 10, message = "Item cost must be equal to or greater than 10kr")
    private Integer pricePerDay;

    @Column(nullable = false)
    @NotNull(message = "Availability must be included")
    private Boolean available;

    @Column(name = "item_condition",  nullable = false)
    @NotNull(message = "Condition must be either NEW, GOOD or WORN")
    @Enumerated(EnumType.STRING)
    private Condition condition;

    @Column
    @Min(value = 0, message = "Total rent count can't be negative")
    private Integer totalRentCount;

    @Column
    @Temporal(TemporalType.TIMESTAMP)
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
