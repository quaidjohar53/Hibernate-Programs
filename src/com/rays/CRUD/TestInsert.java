package com.rays.CRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rays.dto.UserDTO;

public class TestInsert {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		UserDTO dto = new UserDTO();

		dto.setFirstName("quaid");
		dto.setLastName("johar");
		dto.setLogin("quaid@gmail.com");
		dto.setPassword("pass123");

		session.save(dto);

		tx.commit();

	}

}