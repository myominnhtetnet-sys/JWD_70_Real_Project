package com.reposity_test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalTime;

import com.model_test.User_Bean;

public class user_Reposity {
    
	// Insert User
	public  int insert_User(User_Bean obj) {
		
		int i =0;
		
		String sql="insert into user(user_name,user_id,gender) values (?,?,?);";
		
		try(Connection con=DBconnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);) {
			
			ps.setString(1, obj.getUserName());
			ps.setString(2, obj.getUserId());
			ps.setString(3, obj.getGender());
			
			i=ps.executeUpdate();
			if(i>0) {
				try (ResultSet rs = ps.getGeneratedKeys()){
					if(rs.next()) {
						i=rs.getInt(1);
					}
					
				}
			}
			
		} catch (SQLException e) {
			System.out.println("Insert User error : "+e.getMessage());
		} 
		return i;
	}
	
	// Check In User
	public  int CheckInUser(int userId) {
		
		int i =0;
		
		String sql="insert into attandence(user_id)values(?)";
		
		try(Connection con=DBconnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);) {
			
			ps.setInt(1, userId);
			
			i=ps.executeUpdate();

		} catch (SQLException e) {
			System.out.println("Check Out User error : "+e.getMessage());
		} 
		return i;
	}
	
	// Check Out User
	public  int CheckOutUser(int userId) {
		
		int i =0;
		
		String sql="update attandence set check_out=? where user_id=?";
		
		try(Connection con=DBconnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);) {
			
			ps.setTime(1,Time.valueOf(LocalTime.now()));
			ps.setInt(2, userId);
			
			i=ps.executeUpdate();

		} catch (SQLException e) {
			System.out.println("Check Out User error : "+e.getMessage());
		} 
		return i;
	}
	
	// Get User Role Count
	public  int getUserRoleCount(){
		int i =0;
		
		String sql="select count(*)as user_count from user";
		
		try(Connection con=DBconnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);) {
			
			ResultSet rs=ps.executeQuery();
			
			if (rs.next()) {
				i = rs.getInt("user_count");
			}
		} catch (SQLException e) {
			System.out.println("Get User_Counte error : " +e.getMessage());
		}
		return i;
	}
	
	// Get User Id
	public  String getUserId(int id) {
		
		String userId=null;
		
		String sql="select user_id from user where id=?";
		
		try(Connection con=DBconnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);) {
			
			ps.setInt(1, id);
			
			ResultSet rs=ps.executeQuery();
			
			if (rs.next()) {
				userId = rs.getString("user_id");
			}
		} catch (SQLException e) {
			System.out.println("Get User_id error : " +e.getMessage());
		}
		return userId;
	}
	
	// Get By User Id
	public  User_Bean getByUserId(String userId) {
		User_Bean obj = null;
		
		String sql="select * from user where user_id=?";
		
		try(Connection con=DBconnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);) {
			
			ps.setString(1, userId);
			
			ResultSet rs=ps.executeQuery();
			
			if (rs.next()) {
				obj = new User_Bean();
				obj.setId(rs.getInt("id"));
				obj.setUserName(rs.getString("user_name"));
				obj.setGender(rs.getString("gender"));
				obj.setUserId(rs.getString("user_id"));
			}
		} catch (SQLException e) {
			System.out.println("Get User error : " +e.getMessage());
		}
		return obj;
	}
}
