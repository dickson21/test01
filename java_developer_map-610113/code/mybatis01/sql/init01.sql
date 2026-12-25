use javadevmap;
drop table if exists user;
create table user (
    id int,
    name varchar(30),
    age varchar(30),
    phone_num varchar(30),
    address varchar(30),
    departmentID int );

drop table if exists department;
create table department (
    id int,
    name varchar(30)
);

truncate table user;
insert into user values (1,"able","21","1001","bj",1);
insert into user values (2,"bell","22","1002","sh",2);
insert into user values (3,"cat","23","1003","sz",3);

truncate table department;
insert into department values (1,"admin");
insert into department values (2,"account");
insert into department values (3,"it");
