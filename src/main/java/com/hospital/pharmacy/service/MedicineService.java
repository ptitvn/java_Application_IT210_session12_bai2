package com.hospital.pharmacy.service;

import com.hospital.pharmacy.model.Medicine;
import org.springframework.stereotype.Service;

@Service
public class MedicineService {
    public String save(Medicine medicine) {
        return "Đã lưu thuốc: " + medicine.getName();
    }
}
