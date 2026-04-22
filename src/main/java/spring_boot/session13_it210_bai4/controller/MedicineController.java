package spring_boot.session13_it210_bai4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import spring_boot.session13_it210_bai4.model.Medicine;
import spring_boot.session13_it210_bai4.repository.impl.MedicineRepository;

import java.util.List;

@Controller
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineRepository medicineRepository;

    @GetMapping("/expired")
    public String showExpiredMedicines(Model model) {
        List<Medicine> expiredList = medicineRepository.getExpiredMedicines();
        model.addAttribute("list", expiredList);
        model.addAttribute("title", "DANH SÁCH THUỐC HẾT HẠN");
        return "listMedicines";
    }
}