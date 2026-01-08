CREATE TABLE IF NOT EXISTS review
(
    id         BIGSERIAL PRIMARY KEY,
    author     VARCHAR(255),
    date       DATE,
    message    VARCHAR(255),
    rating     INTEGER,
    perfume_id BIGINT
);

-- Note: The perfume_id references perfumes in the main backend service
-- In a proper microservices setup, we would not have a foreign key constraint
-- as services should be loosely coupled
