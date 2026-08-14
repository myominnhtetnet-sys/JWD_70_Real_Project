package com.model_test;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor@Getter@Setter
public class User_Bean {
	
	private int id;
	private String userName;
	private String gender;
	private String userId;
	

	public User_Bean( String userName, String gender, String userId) {
		super();
		this.userName = userName;
		this.gender = gender;
		this.userId = userId;
	}

}
