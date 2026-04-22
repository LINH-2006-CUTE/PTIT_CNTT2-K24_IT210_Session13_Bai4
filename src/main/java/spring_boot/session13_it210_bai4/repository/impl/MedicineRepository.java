package spring_boot.session13_it210_bai4.repository.impl;

import spring_boot.session13_it210_bai4.model.Medicine;

import java.util.List;

public interface MedicineRepository {
    List<Medicine> getExpiredMedicines();
}