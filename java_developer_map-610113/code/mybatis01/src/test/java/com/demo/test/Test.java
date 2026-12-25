package com.demo.test;
import com.demo.bean.User;

import java.io.IOException; 
import java.io.Reader;
import java.util.List;
import java.io.InputStream;

import org.apache.ibatis.io.Resources; 
import org.apache.ibatis.session.SqlSession; 
import org.apache.ibatis.session.SqlSessionFactory; 
import org.apache.ibatis.session.SqlSessionFactoryBuilder; 

import org.junit.Before;

//import com.demo.mapper.UserMapper;
public class Test {
	SqlSession sqlSession = null;
	@Before 
	public void init(){
		String resource = "mybatis-configuration.xml";
		InputStream is = this.getClass().getClassLoader().getResourceAsStream(resource);
		SqlSessionFactory factory = new SqlSessionFactoryBuilder().build(is);
		sqlSession = factory.openSession();
	 } //init
	
	 @org.junit.Test
	 public void testGetUserByID(){
			String stmt = "com.demo.mapper.UserMapper.getUserByID";
			User user = sqlSession.selectOne(stmt,1);
			System.out.println("testGetUserByID");
			System.out.println(user);
			System.out.println(user.getName());
			sqlSession.close();
	} //testGetUserByID
	 
	@org.junit.Test
	public void testGetUserByDepartID() {		
			String stmt = "com.demo.mapper.UserMapper.getUserByDepartmentID";
			List<User> lstUser = sqlSession.selectList(stmt,1);	
			System.out.println("testGetUserByDepartID");
			System.out.println(lstUser);
			System.out.println(lstUser.get(0).getDepartment().getName());
			sqlSession.close();
	} //testGetUserByDepartID	 
	 
	 @org.junit.Test
	 public void testGetUserAll(){		
			String stmt = "com.demo.mapper.UserMapper.getUserAll";
			List<User> lstUser = sqlSession.selectList(stmt);
			System.out.println("testGetUserAll");
			System.out.println(lstUser);
			System.out.println(lstUser.get(0).getName());
			sqlSession.close();
	} //testGetUserAll	 

} //class
