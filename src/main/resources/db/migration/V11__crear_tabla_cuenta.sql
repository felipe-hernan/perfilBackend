create table cuenta (
                        id             bigint        generated always as identity primary key,
                        email          varchar(160)  not null unique,
                        password_hash  varchar(100)  not null,
                        rol            varchar(20)   not null check (rol in ('ADMIN', 'EDITOR')),
                        activa         boolean       not null default true,
                        creada_en      timestamptz   not null default now()
);