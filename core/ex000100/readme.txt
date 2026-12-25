Subject : MyBatis example
Date : 2019-09-23
Author : Dickson.Cheng
Status : OK
Summary :
1-to-1 mapping : association (1 format)
1-to-N mapping : collection (2 format)

User to Deparment (1-to-1 Mapping) : Asssociation
--------------------------------------------------
  <resultMap id="userMap1" type="com.demo.bean.User" >
    <id property="id" column="id" javaType="int" />
    <result property="name" column="name" javaType="String" />
    <result property="age" column="age" javaType="String" />
    <result property="phone_num" column="phone_num" javaType="String" />
    <result property="address" column="address" javaType="String" />
    <result property="departmentID" column="departmentID" javaType="int" />
    <association property="department" column="departmentID" javaType="com.demo.bean.Department"
      select="com.demo.mapper.DepartmentMapper.getDepartmentByID1" />
  </resultMap>

    <resultMap id="userMap2" type="com.demo.bean.User" >
    <id property="id" column="id" javaType="int" />
    <result property="name" column="name" javaType="String" />
    <result property="age" column="age" javaType="String" />
    <result property="phone_num" column="phone_num" javaType="String" />
    <result property="address" column="address" javaType="String" />
    <result property="departmentID" column="d_id" javaType="int" />
    <association property="department" column="departmentID" javaType="com.demo.bean.Department">
      <id property="id" column="d_id" javaType="int" />
      <result property="name" column="d_name" javaType="String"/>
    </association>
  </resultMap>


  <select id="getUserByID2" parameterType="int" resultMap="userMap5">
    select u.id,u.name,u.age,u.phone_num,u.address,d.id d_id, d.name d_name from user01 u, department01 d where u.id=d.id and u.id = #{id}
  </select>

  <select id="getUserByID3" parameterType="int" resultMap="userMap1">
    select * from user01 where id = #{id}
  </select>


Department to User (1-to-N Mapping) : Collection 
-------------------------------------------------
  <resultMap type="com.demo.bean.Department" id="departmentUserMap1">
    <id property="id" column="id" javaType="int" />
    <result property="name" column="name" javaType="string" />
    <collection property="users" column="id"
      select="com.demo.mapper.UserMapper.getUserByDepartmentID1" />   
  </resultMap>

  <resultMap type="com.demo.bean.Department" id="departmentUserMap2">
    <id property="id" column="id" javaType="int" />
    <result property="name" column="name" javaType="string" />
    <collection property="users" ofType="com.demo.bean.User">
      <id property="id" column="id"/>
      <result property="name" column="u_name"/>
      <result property="age" column="age"/>
      <result property="phone_num" column="phone_num"/>
      <result property="address" column="address"/>
      <result property="departmentID" column="departmentID"/>
    </collection> 
  </resultMap>


  <select id="getDepartmentByID2" parameterType="int" resultMap="departmentUserMap1">
    select * from department01 d, user01 u where d.id=u.departmentID and d.id = #{id}
  </select>

  <select id="getDepartmentByID3" parameterType="int" resultMap="departmentUserMap2">
    select d.id,d.name,u.id,u.name u_name,u.age,u.phone_num,u.address,u.departmentID from department01 d, user01 u where d.id=u.departmentID and d.id = #{id}
  </select>

/* Run */
path : src/test/java/com/demo/test
file : Test.java
cmd : Run As > JUnit Test
output :
 testGetUserAll
 [1-1-peter-10-123-addr1, 2-1-mary-12-123-addr2]
 peter
 testGetUserByID
 1-1-peter-10-123-addr1
 peter
 testGetUserByDepartID
 [1-1-peter-10-123-addr1, 2-1-mary-12-123-addr2]
 IT

/* Configuration */
url : localhost:3306
account : root / -
database : javadevmap 
table : user
fields : {id,name,age,phone_num,address}
id : int auto increment
name : varchar
age : varchar
phone_num : varchar
address : varchar
departmentID : int

table : department
id : int auto increment
name : varchar


/* Detail */
Project base : mybatis01
src_base : src/main/java
[src_base]/com.demo.bean : 
 > User.java : entity
 
[src_base]/com.demo.mapper : 
 > UserMapper.xml : bind sql and bean entity
 
src/main/resources : 
 > mybatis-configuration.xml : 
  01# database configuration
  02# mapper
  
  



% mysql -uroot -proot < ./sql/init01.sql
% mysql -uroot -proot -e "select count(*) from test01.user01" //3
% mysql -uroot -proot -e "select count(*) from test01.department01" //3

architecture
src/main/java/com/demo/bean : Department.class, User.class 
src/main/java/com/demo/mapper : DepartmentMapper.xml, UserMapper.xml 

target/com/demo/bean : Department.class, User.class 
target/com/demo/mapper : DepartmentMapper.xml, UserMapper.xml 


// 1-to-1 Mapping
% mvn test -Dtest=Test#getUserByID
getUserByID
1-1-able-21-1001-bj

% mvn test -Dtest=Test#getUserByID2 (*)
getUserByID2
[1-1-able-21-1001-bj]
admin

% mvn test -Dtest=Test#getUserByID3 (*)
getUserByID3
1-1-able-21-1001-bj
admin


% mvn test -Dtest=Test#getUserAll
getUserAll
[1-1-able-21-1001-bj, 2-2-bell-22-1002-sh, 3-3-cat-23-1003-sz]
able

// 1-to-N Mapping
% mvn test -Dtest=Test#getDepartmentByID1
getDepartmentByID1
1-admin

% mvn test -Dtest=Test#getDepartmentByID2 (*)
getDepartmentByID2
1-admin-[1-1-able-21-1001-bj]

% mvn test -Dtest=Test#getDepartmentByID3  (*) //OK-solve name conflict user01.name and department01.name
getDepartmentByID3
1-admin-[1-1-able-21-1001-bj]


