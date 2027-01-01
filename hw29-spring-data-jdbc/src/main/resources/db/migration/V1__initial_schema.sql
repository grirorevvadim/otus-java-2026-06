create table client
(
    id   bigserial primary key,
    name varchar(50)
);

create table address
(
    id        bigserial primary key,
    street    varchar(250),
    client_id bigint not null unique references client (id) on delete cascade
);

create table phone
(
    id        bigserial primary key,
    number    varchar(50),
    client_id bigint not null references client (id) on delete cascade
);