create table experiencia (
                             id           bigint        generated always as identity primary key,
                             cargo        varchar(120)  not null,
                             anio_inicio  integer       not null,
                             anio_fin     integer,
                             descripcion  varchar(1000),
                             logo_url     varchar(500),
                             orden        integer       not null default 0,
                             constraint experiencia_periodo_valido check (anio_fin is null or anio_fin >= anio_inicio)
);