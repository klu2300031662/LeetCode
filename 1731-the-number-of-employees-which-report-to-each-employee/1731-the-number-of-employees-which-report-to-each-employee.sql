# Write your MySQL query statement below
with newTable as(
    select e.employee_id, e.name, e.reports_to, t.age
    from Employees e
    join Employees t
    where e.employee_id = t.reports_to
)

select employee_id, name, count(*) as reports_count, round(avg(age)) as average_age
from newTable
group by employee_id
order by employee_id;
