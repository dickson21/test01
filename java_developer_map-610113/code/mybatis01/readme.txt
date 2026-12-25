Subject : MyBatis example
Created : 20190923
Updated: 20261028
Author : DKC
Status : OK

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
  
  
 /* Question */
   <resultMap type="com.demo.bean.User" id="userMap">
    <id property="id" column="id" javaType="int" />
    <result property="name" column="name" javaType="String" />
    <association property="department" column="id" javaType="com.demo.bean.Department"
      select="com.demo.mapper.DepartmentMapper.getDepartmentByID" />
  </resultMap>
  
    <resultMap id="userMap" type="com.demo.bean.User" >
    <id property="id" column="id" javaType="int" />
    <result property="name" column="name" javaType="String" />
    <association property="department" javaType="com.demo.bean.Department">
     <id property="id" column="id" />
     <result property="name" column="name" />
    </association>
  </resultMap>

% mvn test -Dtest=Test#testGetUserByID
[INFO] Running com.demo.test.Test
testGetUserByID
1-1-able-21-1001-bj
able




