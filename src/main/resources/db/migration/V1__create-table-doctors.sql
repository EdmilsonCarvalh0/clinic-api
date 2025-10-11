CREATE TABLE doctors(
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone_number char(11) NOT NULL,
    crm_number CHAR(6) UNIQUE NOT NULL,
    registration_state CHAR(2) UNIQUE NOT NULL,
    specialty VARCHAR(100) UNIQUE NOT NULL,
    street VARCHAR(100) NOT NULL,
    neighborhood VARCHAR(100) NOT NULL,
    cep VARCHAR(9) NOT NULL,
    city VARCHAR(100) NOT NULL,
    uf CHAR(2) NOT NULL,
    number VARCHAR(20),
    complement VARCHAR(100),
    active BOOLEAN

);