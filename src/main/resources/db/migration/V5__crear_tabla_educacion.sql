create table educacion (
                           id           bigint        generated always as identity primary key,
                           titulo       varchar(150)  not null,
                           institucion  varchar(150)  not null,
                           anio_inicio  integer       not null,
                           anio_fin     integer,
                           descripcion  varchar(1000),
                           orden        integer       not null default 0,
                           constraint educacion_periodo_valido check (anio_fin is null or anio_fin >= anio_inicio)
);