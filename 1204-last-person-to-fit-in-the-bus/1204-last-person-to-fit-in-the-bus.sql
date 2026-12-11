# Write your MySQL query statement below
with fun as(
    select *, sum(weight) over (order by turn) as total_weight
    from Queue
),

rev as(
    select *
    from fun
    where total_weight <= 1000
    order by total_weight desc
)

select person_name
from rev
limit 1;

