create table tbl_member(
    id bigint unsigned auto_increment primary key ,
    member_name varchar(255)  not null,
    member_email varchar(255) unique,
    created_date varchar(255) ,
    updated_date varchar(255)
);


drop table tbl_member;
select * from tbl_member;


create view member as(select * from tbl_member);

select * from member;