package com.demo.test;
import com.demo.bean.User;
import com.demo.bean.Department;

import java.io.IOException; 
import java.io.Reader;
import java.util.List;
import java.io.InputStream;

import org.apache.ibatis.io.Resources; 
import org.apache.ibatis.session.SqlSession; 
import org.apache.ibatis.session.SqlSessionFactory; 
import org.apache.ibatis.session.SqlSessionFactoryBuilder; 

import org.junit.Before;
//import org.junit.Test;

//import com.demo.mapper.UserMapper;
public class Test00 {
	SqlSession sqlSession = null;

    @org.junit.Test
    public void test01() throws IOException {
		String resource = "mybatis-configuration.xml";
		InputStream is = this.getClass().getClassLoader().getResourceAsStream(resource);
		int data = is.read();
		while(data != -1) {
			System.out.print((char)data);
			data = is.read();
		}
		is.close();
	}

	@Before 
	//@org.junit.Test
	public void init() {
		String resource = "mybatis-configuration.xml";
		InputStream is = this.getClass().getClassLoader().getResourceAsStream(resource);
		SqlSessionFactory factory = new SqlSessionFactoryBuilder().build(is);
		sqlSession = factory.openSession();
	 } //init

	
	 @org.junit.Test
	 public void getUserByID1(){
			String stmt = "com.demo.mapper.UserMapper.getUserByID1";
			User user = sqlSession.selectOne(stmt,1);
			//User user = sqlSession.selectOne("getUserByID",1); //NotOK-getUserByID not found,Why?
			System.out.println("getUserByID1");
			System.out.println(user);
			if (user.getDepartment() != null) System.out.println(user.getDepartment().getName());
			sqlSession.close();
	} //getUserByID1

	 @org.junit.Test
	 public void getUserByID2(){
			String stmt = "com.demo.mapper.UserMapper.getUserByID2";
			User user = sqlSession.selectOne(stmt,1);
			System.out.println("getUserByID2");
			System.out.println(user);
			if (user.getDepartment() != null) System.out.println(user.getDepartment().getName());
			sqlSession.close();
	} //getUserByID2

	 @org.junit.Test
	 public void getUserByID3(){
			String stmt = "com.demo.mapper.UserMapper.getUserByID3";
			User user = sqlSession.selectOne(stmt,1);
			System.out.println("getUserByID3");
			System.out.println(user);
			if (user.getDepartment() != null) System.out.println(user.getDepartment().getName());
			sqlSession.close();
	} //getUserByID3
	 
	@org.junit.Test
	public void getUserByDepartmentID1() {		
			String stmt = "com.demo.mapper.UserMapper.getUserByDepartmentID1";
			List<User> lstUser = sqlSession.selectList(stmt,1);	
			System.out.println("getUserByDepartID1");
			System.out.println(lstUser);
			System.out.println(lstUser.get(0).getDepartment().getName());
			sqlSession.close();
	} //testGetUserByDepartID	 

	@org.junit.Test
	public void getUserByDepartmentID2() {		
			String stmt = "com.demo.mapper.UserMapper.getUserByDepartmentID2";
			List<User> lstUser = sqlSession.selectList(stmt,1);	
			System.out.println("getUserByDepartID2");
			System.out.println(lstUser);
			System.out.println(lstUser.get(0).getDepartment().getName());
			sqlSession.close();
	} //testGetUserByDepartID2	

	@org.junit.Test
	public void getUserByDepartmentID3() {		
			String stmt = "com.demo.mapper.UserMapper.getUserByDepartmentID3";
			List<User> lstUser = sqlSession.selectList(stmt,1);	
			System.out.println("getUserByDepartID3");
			System.out.println(lstUser);
			System.out.println(lstUser.get(0).getDepartment().getName());
			sqlSession.close();
	} //testGetUserByDepartID3

	@org.junit.Test
	public void getUserByDepartmentID4() {		
			String stmt = "com.demo.mapper.UserMapper.getUserByDepartmentID4";
			List<User> lstUser = sqlSession.selectList(stmt,1);	
			System.out.println("getUserByDepartID4");
			System.out.println(lstUser);
			System.out.println(lstUser.get(0).getDepartment().getName());
			sqlSession.close();
	} //testGetUserByDepartID4
	 
	 @org.junit.Test
	 public void getUserAll(){		
			String stmt = "com.demo.mapper.UserMapper.getUserAll";
			List<User> lstUser = sqlSession.selectList(stmt);
			System.out.println("getUserAll");
			System.out.println(lstUser);
			System.out.println(lstUser.get(0).getName());
			sqlSession.close();
	} //testGetUserAll	 

	@org.junit.Test 
	public void getDepartmentByID1() {
		String stmt = "com.demo.mapper.DepartmentMapper.getDepartmentByID1";
		Department department = sqlSession.selectOne(stmt,1);
		System.out.println("getDepartmentByID1");
		System.out.println(department);
		
	}

	@org.junit.Test 
	public void getDepartmentByID2() {
		String stmt = "com.demo.mapper.DepartmentMapper.getDepartmentByID2";
		Department department = sqlSession.selectOne(stmt,1);
		System.out.println("getDepartmentByID2");
		System.out.println(department);
	}

	@org.junit.Test 
	public void getDepartmentByID3() {
		String stmt = "com.demo.mapper.DepartmentMapper.getDepartmentByID3";
		Department department = sqlSession.selectOne(stmt,1);
		System.out.println("getDepartmentByID3");
		System.out.println(department);
	}

} //class

/*
Subject : UserMapper test 
Created: 20261029
Updated: 2021029
Status: OK 


% mvn test -Dtest=Test#test01  //OK
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
...
</configuration>

% mvn test -Dtest=Test#getUserByID1
getUserByID1
1-1-able-21-1001-bj


% mvn test -Dtest=Test#getUserByID2 (*)
getUserByID2
[1-1-able-21-1001-bj]
admin

% mvn test -Dtest=Test#getUserByID2 (*)
getUserByID3
1-1-able-21-1001-bj
admin


% mvn test -Dtest=Test#getUserByDepartmentID1 (*) //?-user01.departmentID=0
getUserByDepartID1
[1-0-able-21-1001-bj]
admin

% mvn test -Dtest=Test#getUserByDepartmentID2 //NotOK-deptname miss
getUserByDepartID2
[1-0-able-21-1001-bj]
able

% mvn test -Dtest=Test#getUserByDepartmentID3 //NotOK-deptname miss
getUserByDepartID3
[1-0-able-21-1001-bj]
able

% mvn test -Dtest=Test#getUserByDepartmentID4 //NotOK-deptname miss
getUserByDepartID4
[1-0-able-21-1001-bj]
able

% mvn test -Dtest=Test#getUserAll
getUserAll
[1-1-able-21-1001-bj, 2-2-bell-22-1002-sh, 3-3-cat-23-1003-sz]
able

% mvn test -Dtest=Test#getDepartmentByID1
getDepartmentByID1
1-admin-null

% mvn test -Dtest=Test#getDepartmentByID2
getDepartmentByID2
1-admin-[1-1-able-21-1001-bj]

% mvn test -Dtest=Test#getDepartmentByID3
getDepartmentByID3
1-admin-[1-1-able-21-1001-bj]
*/
