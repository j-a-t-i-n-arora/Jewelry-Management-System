create database shree_shyam_db;								
use shree_shyam_db;

create table inventory (
	item_id INT auto_increment primary key,
    item_name varchar(100) not null,
    category varchar(50) ,
    weight_grams decimal(6,2),
    price_inr decimal(10,2) not null,
    stock_quantity int not null
    );
    
INSERT INTO inventory (item_name, category, weight_grams, price_inr, stock_quantity) 
VALUES 
('22K Gold Floral Ring', 'Ring', 5.50, 35000.00, 12),
('Sterling Silver Chain', 'Necklace', 15.00, 1200.00, 30),
('Diamond Stud Earrings', 'Earrings', 2.00, 45000.00, 5),
('24K Gold Coin', 'Coin', 10.00, 70000.00, 50);

select * from inventory;

alter table inventory add column origin varchar(100) default 'unknown';
desc inventory;

//* adding the sales_ledger table*/
use shree_shyam_db;
create table sales_ledger (
	sale_id int auto_increment primary key,
    item_id int,
    quantity_sold int ,
    total_price decimal(10,2),
    sale_date timestamp default current_timestamp,
    foreign key (item_id) references inventory(item_id)
);

