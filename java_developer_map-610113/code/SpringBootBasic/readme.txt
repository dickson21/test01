Subject : SpringBoot 
Author : Dickson.Cheng
Date : 2019-06-19
Status : OK

Run :
Path : src/main/java
Package : com.javadevmap.basic
File : SpringBootBasicApplication.java
Run as : Spring Boot App

In Chrome :
http://localhost:18088/SpringBoot [OK]
>
Whitelabel Error Page
This application has no explicit mapping for /error, so you are seeing this as a fallback.
Wed Jun 19 11:31:33 CST 2019
There was an unexpected error (type=Not Found, status=404).
No message available

http://localhost:18088/SpringBoot/hello [OK]
> ******hello Spring Boot******

http://localhost:18088/SpringBoot/fish [OK]
> {"weight":500,"desc":"i am fish"}

http://localhost:18088/SpringBoot/tiger [OK]
> {"weight":500,"desc":"i am tiger"}

Setup :
01# create database
name : javadevmap
charset : utf-8
collation : utf8_unicode_ci

/* application.yml */
Path : src/main/resources
File : application.yml

spring: 
  application: 
    name: springbootbasic
  datasource:
    driver-class-name: com.mysql.jdbc.Driver
    url: jdbc:mysql://39.106.10.196:3306/javadevmap?characterEncoding=utf-8
    username: root
    password: mypass
  jpa:
    database-platform: org.hibernate.dialect.MySQL5Dialect
    hibernate:
      ddl-auto: update
      
      
      
      
      