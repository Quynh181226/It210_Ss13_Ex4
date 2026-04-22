package com.bai5.repository;

import com.bai5.model.BenhNhan;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BenhNhanRepository {

	private final SessionFactory sessionFactory;

	public BenhNhanRepository(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	public List<BenhNhan> findAll() {
		try (Session session = sessionFactory.openSession()) {
			return session.createQuery("from BenhNhan b order by b.maBenhNhan", BenhNhan.class).getResultList();
		}
	}

	public Optional<BenhNhan> findById(Integer id) {
		try (Session session = sessionFactory.openSession()) {
			return Optional.ofNullable(session.find(BenhNhan.class, id));
		}
	}

	public Optional<BenhNhan> findByMaBenhNhan(String maBenhNhan) {
		try (Session session = sessionFactory.openSession()) {
			BenhNhan benhNhan = session.createQuery(
							"from BenhNhan b where b.maBenhNhan = :ma", BenhNhan.class)
					.setParameter("ma", maBenhNhan)
					.uniqueResult();
			return Optional.ofNullable(benhNhan);
		}
	}
}
