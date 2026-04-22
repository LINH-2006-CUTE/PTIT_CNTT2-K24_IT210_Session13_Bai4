package spring_boot.session13_it210_bai4.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import spring_boot.session13_it210_bai4.model.Medicine;
import spring_boot.session13_it210_bai4.repository.impl.MedicineRepository;

import java.util.Date;
import java.util.List;

@Repository
public class MedicineRepositoryImpl implements MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Medicine> getExpiredMedicines() {
        Session session = sessionFactory.openSession();
        try {
            String hql = "FROM Medicine m WHERE m.expiryDate < :today";

            return session.createQuery(hql, Medicine.class)
                    .setParameter("today", new Date())
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
}