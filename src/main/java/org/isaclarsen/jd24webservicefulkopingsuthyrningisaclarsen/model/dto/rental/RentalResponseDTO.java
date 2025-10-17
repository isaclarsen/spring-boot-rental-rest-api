package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental;

import java.time.LocalDate;

//Response dto för rental, tar bort sårbara attributer från user och item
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

    //Skapar en summering av User och visar i response för GET rental utan att läcka andra sårbara attributer från User.
    public static class UserSummaryDto {
        private Integer id;
        private String firstName;
        private String lastName;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getFirstName() {
            return this.firstName = firstName;
        }

        public void setFirstName(String fullName) {
            this.firstName = fullName;
        }

        public String getLastName() {
            return this.lastName = lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
    }

    //Skapar en summering av Item och visar i response för GET /api/rental utan att läcka andra sårbara attributer från Item.
    public static class ItemSummaryDto {
        private Integer id;
        private String name;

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
    }
}
