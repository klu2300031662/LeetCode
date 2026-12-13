# Write your MySQL query statement below
with lowSalary as(
    select sum(1) as low
    from Accounts
    where income < 20000
),

avgSalary as(
    select sum(1) as average
    from Accounts
    where income >= 20000 and income <= 50000
),

highSalary as(
    select sum(1) as high
    from Accounts
    where income > 50000
)

select 'Low Salary' as category, coalesce(low, 0) as accounts_count
from lowSalary

union 

select 'Average Salary', coalesce(average, 0)
from avgSalary

union

select 'High Salary', coalesce(high, 0)
from highSalary;