package com.example.microservices_ss11_ls01.service;

import com.example.microservices_ss11_ls01.entity.Medicine;
import com.example.microservices_ss11_ls01.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicineService {

    private final MedicineRepository medicineRepository;

    @Cacheable(value = "medicines", key = "#id")
    public Medicine getMedicineById(Long id) {
        System.out.println(">>> Đang truy vấn Database cho thuốc ID = " + id);
        return medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc ID: " + id));
    }

    public Medicine createMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    @CacheEvict(value = "medicines", key = "#medicine.id")
    public Medicine updateMedicine(Medicine medicine) {
        Medicine existing = medicineRepository.findById(medicine.getId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc ID: " + medicine.getId()));

        existing.setName(medicine.getName());
        existing.setCategory(medicine.getCategory());
        existing.setPrice(medicine.getPrice());
        existing.setDescription(medicine.getDescription());

        System.out.println(">>> Đang cập nhật Database và XÓA CACHE cho thuốc ID = " + medicine.getId());
        return medicineRepository.save(existing);
    }
}