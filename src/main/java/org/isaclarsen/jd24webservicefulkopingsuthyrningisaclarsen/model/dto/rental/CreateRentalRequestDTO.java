package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

//DTO för att skapa en ny rental med POST.
//Id är inte med då det genereras automatiskt från entiteten.
public class CreateRentalRequestDTO {
    @NotNull(message = "User ID can't be null")
    private Integer userId;

    @NotNull(message = "Item ID can't be null")
    private Integer itemId;

    @NotNull(message = "Start date can't be null")
    @FutureOrPresent(message = "Start date must be today or in the future")
    private LocalDate  startDate;

    @NotNull(message = "End date can't be null")
    @FutureOrPresent(message = "End date must be today or in the future")
    private LocalDate endDate;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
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
