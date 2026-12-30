# Write your MySQL query statement below
#select name as Customers from Customers where id not in (select customerId from Orders);
SELECT name AS Customers FROM customers c left JOIN orders o ON c.id = o.customerId WHERE o.customerId IS NULL;