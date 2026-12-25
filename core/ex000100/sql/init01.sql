use test01;
drop table if exists user01;
create table user01 (
    id int,
    name varchar(30),
    age varchar(30),
    phone_num varchar(30),
    address varchar(30),
    departmentID int );

drop table if exists department01;
create table department01 (
    id int,
    name varchar(30)
);

truncate table user01;
insert into user01 values (1,"able","21","1001","bj",1);
insert into user01 values (2,"bell","22","1002","sh",2);
insert into user01 values (3,"cat","23","1003","sz",3);

truncate table department01;
insert into department01 values (1,"admin");
insert into department01 values (2,"account");
insert into department01 values (3,"it");
