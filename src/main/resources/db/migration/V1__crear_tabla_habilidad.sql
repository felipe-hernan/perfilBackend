create table habilidad (
                           id          bigint      generated always as identity primary key,
                           nombre      varchar(60) not null,
                           porcentaje  integer     not null check (porcentaje between 0 and 100),
                           orden       integer     not null default 0
);