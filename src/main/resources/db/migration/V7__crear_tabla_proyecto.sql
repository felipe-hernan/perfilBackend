create table proyecto (
                          id           bigint        generated always as identity primary key,
                          nombre       varchar(150)  not null,
                          descripcion  varchar(1000),
                          anio         integer       not null,
                          imagen_url   varchar(500),
                          link_url     varchar(500),
                          orden        integer       not null default 0
);