select * from orders
select * from order_items

SELECT
    o.id as order_id,
    c.name,
    sum(oi.quantity * oi.unit_price)
from orders o
join customers c on c.id = o.customer_id
join order_items oi on oi.order_id = o.id
WHERE o.status = 'COMPLETED'
GROUP BY o.id, c.name
ORDER BY o.id asc