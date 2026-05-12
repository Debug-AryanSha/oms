INSERT INTO user (name, email, password, role, created_at, active)
VALUES ("test", "test@gmail.com", "test", "USER", now(), 1);

INSERT INTO user (name, email, password, role, created_at, active)
VALUES ("test2", "test2@gmail.com", "test2", "USER", now(), 1);

INSERT INTO user (name, email, password, role, created_at, active)
VALUES ("aryan", "aryan@gmail.com", "byeworld", "ADMIN", now(), 1);

-- need to hash the password with logic.

INSERT INTO product (name, price, stock_quantity, created_at)
VALUES ("product1",100.00,10, now());

INSERT INTO product (name, price, stock_quantity, created_at)
VALUES ("product2",119.99,2, now());

INSERT INTO product (name, price, stock_quantity, created_at)
VALUES ("product3",50.00,5, now());