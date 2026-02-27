package com.book.Entity;

import java.time.LocalDate;

import lombok.Data;

@Data
public class User {
	private long id;
	private String userId;
	private String password;
	private String adddress;
	private String tel;
	private LocalDate createdAt;
}
