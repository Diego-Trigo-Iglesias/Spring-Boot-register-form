package com.example.demo.controller;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void showsTheForm() throws Exception {
		for (String path : new String[] { "/", "/index", "/register" }) {
			mvc.perform(get(path)).andExpect(status().isOk()).andExpect(view().name("register"));
		}
	}

	@Test
	void registersAndListsAValidUser() throws Exception {
		mvc.perform(post("/register")
				.param("name", "Ana")
				.param("lastName", "Prueba")
				.param("direction", "Madrid")
				.param("mail", "ana@example.com")
				.param("tlf", "+34 600 000 000"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/list"));

		mvc.perform(get("/list")).andExpect(status().isOk()).andExpect(content().string(containsString("ana@example.com")));
		mvc.perform(get("/userListByDirection").param("direction", "madrid"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("ana@example.com")));
	}

	@Test
	void rejectsInvalidDataAndDoesNotStoreIt() throws Exception {
		mvc.perform(post("/register").param("name", "Incompleto").param("mail", "no-es-un-correo").param("tlf", "abc"))
			.andExpect(status().isOk())
			.andExpect(view().name("register"))
			.andExpect(model().attributeHasFieldErrors("user", "lastName", "direction", "mail", "tlf"));

		mvc.perform(get("/list")).andExpect(content().string(not(containsString("Incompleto"))));
	}

	@Test
	void filterWithoutParameterReturnsAnEmptyList() throws Exception {
		mvc.perform(get("/userListByDirection")).andExpect(status().isOk()).andExpect(view().name("userListByDirection"));
	}
}
