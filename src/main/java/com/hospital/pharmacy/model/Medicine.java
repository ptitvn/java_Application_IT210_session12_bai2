package com.hospital.pharmacy.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class Medicine {
    @NotBlank(message = "Tên thuốc không được để trống")
    private String name;

    @Positive(message = "Giá thuốc phải lớn hơn 0")
    private double price;
}
