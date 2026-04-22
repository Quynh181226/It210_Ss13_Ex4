package com.bai4.repository;

import com.bai4.model.entity.Medicine;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class MedicineRepository {

    private final EntityManager entityManager;

    @Transactional(readOnly = true)
    public List<Medicine> findExpiredMedicines(LocalDate today) {
        Session session = entityManager.unwrap(Session.class);
        String hql = "FROM Medicine m WHERE m.expiryDate < :today ORDER BY m.expiryDate ASC";

        return session.createQuery(hql, Medicine.class)
                .setParameter("today", today)
                .getResultList();
    }
}
