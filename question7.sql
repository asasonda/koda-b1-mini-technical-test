WITH completed_order as (
    SELECT
        o.customer_id,
        c.name,
        sum(oi.quantity * oi.unit_price) as total_spending
    from orders o
    join customers c on c.id = o.customer_id
    join order_items oi on oi.order_id = o.id
    WHERE o.status = 'COMPLETED'
    GROUP BY o.id, c.name
    ORDER BY o.id asc
)
SELECT
    co.customer_id,
    co.name,
    SUM(co.total_spending) as spending
from completed_order co
GROUP BY co.customer_id, co.name
HAVING SUM(co.total_spending) >= 1000000