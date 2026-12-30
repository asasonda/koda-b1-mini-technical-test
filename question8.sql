SELECT
    id as product_id,
    name as product_name,
    price
from products
WHERE price > (
    select avg(p.price)
    from products p
)
ORDER BY price desc