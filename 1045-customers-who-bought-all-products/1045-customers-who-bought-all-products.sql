# Write your MySQL query statement below
with Products as(
    select count(*) as products_count
    from Product
),

Customers as(
    select customer_id, count(distinct product_key) as cnt
    from Customer
    group by customer_id
)

select customer_id 
from Customers
where cnt in(
    select products_count
    from Products
);