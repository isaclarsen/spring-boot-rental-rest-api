package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.dto.rental;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import java.time.LocalDate;

public class RentalResponseDTO {
    private Integer id;
    private LocalDate startDate;
    private LocalDate endDate;
    private UserSummaryDto user;
    private ItemSummaryDto item;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public UserSummaryDto getUser() {
        return user;
    }

    public void setUser(UserSummaryDto user) {
        this.user = user;
    }

    public ItemSummaryDto getItem() {
        return item;
    }

    public void setItem(ItemSummaryDto item) {
        this.item = item;
    }

    //Skapar en summering av User för att kunna hämta det i kontrollern och inte läcka andra sårbara attributer.
    public static class UserSummaryDto {
        private Integer id;
        private String firstName;
        private String lastName;

        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        public String getfirstName() { return this.firstName = firstName; }
        public void setFirstName(String fullName) { this.firstName = fullName; }
        public String getlastName() { return this.lastName = lastName; }
        public void setlastName(String lastName) { this.lastName = lastName; }
    }

    //Skapar en summering av Item för att kunna hämta det i kontrollern och inte läcka andra sårbara attributer.
    public static class ItemSummaryDto {
        private Integer id;
        private String name;

        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
}
