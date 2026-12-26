package com.example.demo.model.dao;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.example.demo.model.entity.UsersEntity;

class UserDAOTests {

	private final UserDAO dao = new UserDAO();

	@Test
	void assignsConsecutiveCodes() {
		dao.addUser(user("Ana", "Madrid"));
		dao.addUser(user("Luis", "Vigo"));

		assertThat(dao.getUsers()).extracting(UsersEntity::getCode).containsExactly(1L, 2L);
	}

	@Test
	void filtersByDirectionIgnoringCase() {
		dao.addUser(user("Ana", "Madrid"));
		dao.addUser(user("Luis", "Vigo"));

		assertThat(dao.getUsersByDirection("mADRID")).extracting(UsersEntity::getName).containsExactly("Ana");
		assertThat(dao.getUsersByDirection("Lugo")).isEmpty();
	}

	@Test
	void toleratesNullDirections() {
		dao.addUser(user("Ana", null));

		assertThat(dao.getUsersByDirection("Madrid")).isEmpty();
		assertThat(dao.getUsersByDirection(null)).isEmpty();
	}

	private static UsersEntity user(String name, String direction) {
		return new UsersEntity(0, name, "Prueba", direction, "prueba@example.com", "600000000");
	}
}
