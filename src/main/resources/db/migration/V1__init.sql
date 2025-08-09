create table users(
	id bigint auto_increment primary key,
    username varchar(255) not null,
    email varchar(255) not null unique,
    mobile_number varchar(15) not null unique
);

create table orders(
    id bigint auto_increment primary key,
    order_date DATE not null,
    amount decimal(10, 2) not null,
    user_id bigint not null,
    constraint fk_user FOREIGN KEY (user_id) REFERENCES users(id)
)

