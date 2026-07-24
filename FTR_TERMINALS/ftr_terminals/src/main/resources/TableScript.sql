create database freight_transport_region_terminals;

use freight_transport_region_terminals;

drop table if exists ftr_terminals;

create table ftr_terminals(
terminal_id bigint auto_increment primary key,
terminal_name varchar(30),
country varchar(30),
item_type varchar(100),
terminal_description varchar(25),
capacity BigInt,
available_capacity BigInt,
status varchar(15),
harbor_location varchar(25)

);

select * from ftr_terminals;