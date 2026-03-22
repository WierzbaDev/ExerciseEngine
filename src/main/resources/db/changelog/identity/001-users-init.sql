CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       keycloak_id TEXT NOT NULL,
                       email VARCHAR(255) NOT NULL,
                       username VARCHAR(255) NOT NULL,
                       birthdate DATE NOT NULL,
                       status VARCHAR(50) NOT NULL
);

CREATE UNIQUE INDEX uk_users_keycloak_id ON users(keycloak_id);
CREATE UNIQUE INDEX uk_users_email ON users(email);
CREATE UNIQUE INDEX uk_users_username ON users(username);