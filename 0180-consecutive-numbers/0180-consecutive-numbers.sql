# Write your MySQL query statement below
select distinct num as ConsecutiveNums
from(
    select num,
    lead(num, 1) over (order by id) as prev1,
    lead(num, 2) over (order by id) as prev2
    from Logs
)t
where num = prev1 and prev1 = prev2;