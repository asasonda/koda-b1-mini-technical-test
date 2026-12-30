WITH best_selling as(
    select
        p.category as category,
        p.name as product_name,
        sum(oi.quantity) as total_sold
    from products p
    join order_items oi on oi.product_id = p.id
    join orders o on o.id = oi.order_id
    WHERE o.status = 'COMPLETED'
    GROUP BY p.category, p.name
)
SELECT
    bss.category,
    bss.product_name,
    bss.total_sold
from best_selling bss
WHERE bss.total_sold = (
    SELECT MAX(bsss.total_sold)
    from best_selling bsss
    WHERE bsss.category = 'Accessories'
) or bss.total_sold = (
    SELECT MAX(bssi.total_sold)
    from best_selling bssi
    WHERE bssi.category = 'Electronics'
)
ORDER BY bss.total_sold desc