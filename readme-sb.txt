Subject : spring boot database configuration
Created : 20211107
Author : dicckson.cheng
Status : OK
Setup:
- sb@2.7.18 vs Java8
Source : 
 subject : sb crudrepo exmple (h2 file database)
 path = java/database/h2/spring-boot-demo
Detail :
spring.jpa.hibernate.ddl-auto = -
- drop table if exist
- create table if not exist


-- Remark --
00# create project template
mvn archetype:generate -DgroupId=com.example -DartifactId=spring_boot -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false

01# H2 database configure
[h2 database]
server mode : String url = "jdbc:h2:tcp://localhost:9092/~/database/h2/test02";
file mode : String url="jdbc:h2:~/database/h2/test02";

create table article(article_id INT PRIMARY KEY, title VARCHAR(255), category VARCHAR(255));
insert into article values (1,'java hoot','java');
insert into article values (2,'java bible','java');
insert into article(article_id, title, category) values (3,'java8 fundamental','java');
select * from article;

02# MySql database configure
[mysql database]
create table articles(article_id integer not null primary key, title varchar(50), category varchar(50));
insert into article values (1,'java hoot','java');

03# Auto Create table
spring.jpa.hibernate.ddl-auto = [none, create, create-drop, update, validate]
none :
stop any table creation
create:
每次应用启动的时候会重新根据实体建立表，之前的表和数据都会被删除。
create-drop:
和上面的功能一样，但是多了一样，就是在应用关闭的时候，也就是sessionFactory一关闭，会把表删除。
update:
最常用的，第一次启动根据实体建立表结构，之后启动会根据实体的改变更新表结构，之前的数据都在。
validate:
会验证创建数据库表结构，只会和数据库中的表进行比较，不会创建新表，但是会插入新值，运行程序会校验实体字段与数据库已有的表的字段类型是否相同，不同会报错

04# Database initialize
 spring.sql.init.mode = [always, embedded, never]
 - always – always initialize the database
 - embedded – always initialize if an embedded database is in use. This is the default if the property value is not specified.
 - never – never initialize the database

05# Auto Create + Populate table
ans : sql annotation
@Sql({"/employees_schema.sql", "/import_employees.sql"})
@SpringBootApplication
public class MyApplication {
	public static void main(String[] args) {SpringApplication.run(MyApplication.class, args);}
}

06# SB auto create table if not exist why .Why?
reason : spring.jpa.generate-dll = true by default
file = application.properties
content :
 spring.jpa.generate-ddl=true
 spring.jpa.hibernate.ddl-auto=create

07# Select application.properties in runtime
ans : property-source annotation
@Configuration
@PropertySource("classpath:foo.properties")
@SpringBootApplication
public class MyApplication {
	public static void main(String[] args) {SpringApplication.run(MyApplication.class, args);}
}

-- Run --
$> mvn -f pom-h2.xml clean package
$> mvn -f pom-h2.xml spring-boot:run
url : http://localhost:8080/user/articles
[]


