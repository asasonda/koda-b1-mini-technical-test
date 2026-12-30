select 
    DISTINCT
    c.id as customer_id,
    c.name as customer_name
from customers c
left join orders o on o.customer_id = c.id
WHERE o.status is NULL or o.status = 'PENDING' or o.status = 'CANCELLED'
order by c.id asc