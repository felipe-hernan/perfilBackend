create table perfil (
                        id           bigint        generated always as identity primary key,
                        nombre       varchar(80)   not null,
                        apellido     varchar(80)   not null,
                        titulo       varchar(120),
                        profesion    varchar(120),
                        ubicacion    varchar(120),
                        descripcion  varchar(1000),
                        imagen_url   varchar(500)
);