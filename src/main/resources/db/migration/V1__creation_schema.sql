CREATE TABLE user
(
    id        BIGINT       NOT NULL AUTO_INCREMENT,
    name      VARCHAR(255) NULL DEFAULT NULL,
    email     VARCHAR(255) NOT NULL,
    password  VARCHAR(255) NULL DEFAULT NULL,
    role      VARCHAR(50)  NOT NULL,
    created_at TIMESTAMP NULL DEFAULT NULL,
    active    TINYINT(1) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE orders
(
    id           BIGINT      NOT NULL AUTO_INCREMENT,
    user_id      BIGINT      NOT NULL,
    status       VARCHAR(50) NOT NULL,
    total_amount DECIMAL     NOT NULL,
    ordered_at   TIMESTAMP   NOT NULL,
    PRIMARY KEY (id)
);


CREATE TABLE product
(
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    name           VARCHAR(100) NOT NULL,
    price          DECIMAL      NOT NULL,
    stock_quantity INT          NOT NULL,
    created_at     TIMESTAMP    NOT NULL,
    PRIMARY KEY (id)
);


CREATE TABLE order_item
(
    id         BIGINT  NOT NULL AUTO_INCREMENT,
    order_id   BIGINT  NOT NULL,
    product_id BIGINT  NOT NULL,
    quantity   INT     NOT NULL,
    unit_price DECIMAL NOT NULL,
    PRIMARY KEY (id)
);

