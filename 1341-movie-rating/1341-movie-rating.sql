# Write your MySQL query statement below
with usersMovieCnt as(
    select u.name as userName, count(*) over(partition by m.user_id) as movieCnt
    from Users u
    left join MovieRating m
    on u.user_id = m.user_id
),

moviesOnFeb as(
    select m.title as title, r.rating as rating
    from Movies m
    left join MovieRating r
    on m.movie_id = r.movie_id
    where r.created_at between '2020-02-01' and '2020-02-29'
),

febAvg as(
    select title, avg(rating) as average
    from moviesOnFeb
    group by title
)
(
select userName as results
from usersMovieCnt
group by userName
order by movieCnt desc, userName asc
limit 1)

union all

(select title
from febAvg
order by average desc, title asc
limit 1)
