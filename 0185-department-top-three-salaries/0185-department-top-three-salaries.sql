# Write your MySQL query statement below
with dense as(
    select *
    from(
        select *, dense_rank() over(partition by departmentId order by salary desc) as den_rank
        from Employee
    )t
    where den_rank <= 3
)

select d.name as Department, e.name as Employee, e.salary as Salary
from Department d
join dense e
on e.departmentId = d.id;