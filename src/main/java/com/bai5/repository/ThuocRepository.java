package com.bai5.repository;

import com.bai5.model.Thuoc;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ThuocRepository {

	private final SessionFactory sessionFactory;

	public ThuocRepository(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	public List<Thuoc> findAll() {
		try (Session session = sessionFactory.openSession()) {
			return session.createQuery("from Thuoc t order by t.tenThuoc", Thuoc.class).getResultList();
		}
	}

	public Optional<Thuoc> findById(Integer id) {
		try (Session session = sessionFactory.openSession()) {
			return Optional.ofNullable(session.find(Thuoc.class, id));
		}
	}
}
