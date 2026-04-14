package com.re.session8_bai3.model;

import com.re.session8_bai3.custom_validator.MultipleOfTenThousand;
import jakarta.validation.constraints.*;

public class UserDto {

    @NotBlank(message = "Tên không được để trống")
    private String username;

    @NotNull(message = "Số tiền không được để trống")
    @Positive(message = "Số tiền phải là số dương")
    @MultipleOfTenThousand
    private Double balance;

    public UserDto() {
    }

    public UserDto(Double balance, String username) {
        this.balance = balance;
        this.username = username;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
