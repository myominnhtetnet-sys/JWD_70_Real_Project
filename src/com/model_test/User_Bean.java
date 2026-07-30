package com.model_test;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter@Setter@NoArgsConstructor
public class User_Bean {
	
	private int id;
	private String userName;
	private String gender;
	private String userId;
	
	public User_Bean(String userName,String gender, String userId) {
		super();
		this.userName = userName;
		this.userId = userId;
		this.gender = gender;
	}
}
