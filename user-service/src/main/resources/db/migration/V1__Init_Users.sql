CREATE SEQUENCE users_id_seq START 4;

CREATE TABLE users
(
    id                  BIGINT PRIMARY KEY  DEFAULT nextval('users_id_seq'),
    activation_code     VARCHAR(255),
    active              BOOLEAN,
    address             VARCHAR(255),
    city                VARCHAR(255),
    email               VARCHAR(255),
    first_name          VARCHAR(255),
    last_name           VARCHAR(255),
    password            VARCHAR(255),
    password_reset_code VARCHAR(255),
    phone_number        VARCHAR(255),
    post_index          VARCHAR(255),
    provider            VARCHAR(255)
);

CREATE TABLE user_role
(
    user_id BIGINT NOT NULL,
    roles   VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users (id)
);

-- Insert default users (password: admin)
INSERT INTO users (id, activation_code, active, address, city, email, first_name, last_name, password, phone_number, post_index, provider)
VALUES (1, NULL, true, NULL, NULL, 'admin@gmail.com', 'Admin', 'Admin', '$2a$08$eApn9x3qPiwp6cBVRYaDXed3J/usFEkcZbuc3FDa74bKOpUzHR.S.', NULL, NULL, 'LOCAL'),
       (2, NULL, true, 'Wall Street1', 'New York', 'test123@test.com', 'John', 'Doe', '$2a$08$eApn9x3qPiwp6cBVRYaDXed3J/usFEkcZbuc3FDa74bKOpUzHR.S.', '1234567890', '1234567890', 'LOCAL'),
       (3, NULL, true, 'Tverskaya street 1', 'Moscow', 'ivan123@test.com', 'Ivan', 'Ivanov', '$2a$08$eApn9x3qPiwp6cBVRYaDXed3J/usFEkcZbuc3FDa74bKOpUzHR.S.', '1234567890', '1234567890', 'LOCAL');

INSERT INTO user_role (user_id, roles)
VALUES (1, 'ADMIN'),
       (2, 'USER'),
       (3, 'USER');
