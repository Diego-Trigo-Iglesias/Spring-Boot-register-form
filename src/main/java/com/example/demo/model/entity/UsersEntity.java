package com.example.demo.model.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UsersEntity {
	private long code;

	@NotBlank(message = "El nombre es obligatorio")
	private String name;

	@NotBlank(message = "El apellido es obligatorio")
	private String lastName;

	@NotBlank(message = "La dirección es obligatoria")
	private String direction;

	@NotBlank(message = "El correo es obligatorio")
	@Email(message = "El correo no es válido")
	private String mail;

	@NotBlank(message = "El teléfono es obligatorio")
	@Pattern(regexp = "|\\+?[0-9 ()-]{6,20}", message = "El teléfono no es válido")
	private String tlf;
	
	public UsersEntity() {
		super();
	}
	
	public UsersEntity(long code, String name, String lastName, String direction, String mail, String tlf) {
		super();
		this.code = code;
		this.name = name;
		this.lastName = lastName;
		this.direction = direction;
		this.mail = mail;
		this.tlf = tlf;
	}


	public long getCode() {
		return code;
	}
	public void setCode(long code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getTlf() {
		return tlf;
	}
	public void setTlf(String tlf) {
		this.tlf = tlf;
	} 
	
	
	
}
