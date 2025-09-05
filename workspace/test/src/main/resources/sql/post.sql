create table tbl_post(
    id bigint unsigned auto_increment primary key ,
    post_title varchar(255),
    post_content varchar(255),
    created_date datetime default current_timestamp,
    updated_date datetime default current_timestamp
);
drop table tbl_post;
select * from tbl_post;
delete from tbl_post where id=4;