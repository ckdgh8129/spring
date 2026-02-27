package com.book.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;


import com.book.Entity.User;



@Mapper
public interface UserRepository {

	
	
		//게시글 저장 메서드
	public int save(User user);
	
	//게시글 전부 조회 메서드
	public List<User> findAll();
}

 