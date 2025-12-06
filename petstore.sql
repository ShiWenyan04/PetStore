-- 创建数据库
CREATE DATABASE petstore;
USE petstore;
-- 创建宠物分类表
CREATE TABLE category
(
    id int auto_increment primary key,
    name varchar(255) not null
) charset = utf8;
-- 创建宠物表
CREATE TABLE pets
(
    id int auto_increment primary key,
    category_id int not null,
    title varchar(50) not null,
    tag varchar(50) not null,
    photo varchar(50)  not null,
    price decimal(10, 2) default 0.00 not null,
    stock int default 0  not null,
    ondate datetime not null,
    descs varchar(1000) not null,
    constraint fk_category_id
        foreign key (category_id) references category (id)
) charset = utf8;
-- 创建用户表
CREATE TABLE users
(
    id int auto_increment primary key,
    username varchar(50) not null,
    pwd varchar(50) not null,
    realname varchar(50) not null,
    email varchar(50) not null,
    phone varchar(50) not null,
    address varchar(100) not null,
    deposit decimal(10, 2) default 0.00 not null
)   charset = utf8;
-- 创建订单表
CREATE TABLE orders
(
    id int auto_increment primary key,
    user_id int not null,
    createdate datetime not null,
    state varchar(50) not null,
    name varchar(50) not null,
    phone varchar(50) not null,
    address varchar(200) not null,
    totalprice decimal(10, 2) not null,
    constraint fk_user_id
        foreign key (user_id) references users (id)
) charset = utf8;
-- 创建订单明细表
CREATE TABLE orderdetail
(
    id int auto_increment primary key,
    order_id int not null,
    pet_id int not null,
    quantity int not null,
    price decimal(10, 2) not null,
    subtotal decimal(10, 2) not null,
    constraint fk_order_id
        foreign key (order_id) references orders (id),
    constraint fk_pet_id
        foreign key (pet_id) references pets (id)
) charset = utf8;
