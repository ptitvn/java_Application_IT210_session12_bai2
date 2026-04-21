package com.hospital.pharmacy.controller;

import com.hospital.pharmacy.model.Medicine;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicines")
public class MedicineController {

    @PostMapping
    public String addMedicine(@Valid @RequestBody Medicine medicine) {
        return "Thuốc " + medicine.getName() + " đã được thêm với giá " + medicine.getPrice();
    }
}
