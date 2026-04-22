package com.bai5.repository;

import com.bai5.model.DonThuoc;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DonThuocRepository {

	private final SessionFactory sessionFactory;

	public DonThuocRepository(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	public List<DonThuoc> findAll() {
		try (Session session = sessionFactory.openSession()) {
			return session.createQuery(
						"select d from DonThuoc d " +
								"join fetch d.benhNhan " +
								"join fetch d.thuoc " +
								"order by d.id desc", DonThuoc.class)
					.getResultList();
		}
	}

	public Optional<DonThuoc> findById(Integer id) {
		try (Session session = sessionFactory.openSession()) {
			DonThuoc donThuoc = session.createQuery(
						"select d from DonThuoc d " +
								"join fetch d.benhNhan " +
								"join fetch d.thuoc " +
								"where d.id = :id", DonThuoc.class)
					.setParameter("id", id)
					.uniqueResult();
			return Optional.ofNullable(donThuoc);
		}
	}

	public List<DonThuoc> findByMaBenhNhan(String maBenhNhan) {
		try (Session session = sessionFactory.openSession()) {
			return session.createQuery(
						"select d from DonThuoc d " +
								"join fetch d.benhNhan b " +
								"join fetch d.thuoc t " +
								"where lower(b.maBenhNhan) like lower(:ma) " +
								"order by d.id desc", DonThuoc.class)
					.setParameter("ma", "%" + maBenhNhan.trim() + "%")
					.getResultList();
		}
	}

	public void save(DonThuoc donThuoc) {
		executeInTransaction(session -> session.persist(donThuoc));
	}

	public void update(DonThuoc donThuoc) {
		executeInTransaction(session -> session.merge(donThuoc));
	}

	public void deleteById(Integer id) {
		executeInTransaction(session -> {
			DonThuoc existing = session.find(DonThuoc.class, id);
			if (existing != null) {
				session.remove(existing);
			}
		});
	}

	private void executeInTransaction(java.util.function.Consumer<Session> action) {
		Transaction transaction = null;
		try (Session session = sessionFactory.openSession()) {
			transaction = session.beginTransaction();
			action.accept(session);
			transaction.commit();
		} catch (RuntimeException ex) {
			if (transaction != null) {
				transaction.rollback();
			}
			throw ex;
		}
	}
}
