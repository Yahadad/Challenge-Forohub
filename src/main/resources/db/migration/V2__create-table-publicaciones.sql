create table publicaciones (
    id bigint not null auto_increment,
    usuario_id bigint not null,
    titulo varchar(255) not null,
    mensaje varchar(255) not null,
    estado_de_la_publicacion varchar(100) not null,
    curso varchar(255) not null,
    tipo_de_publicacion varchar(100) not null,
    fecha_de_creacion datetime not null,

    primary key(id),

    constraint fk_publicaciones_usuario_id foreign key(usuario_id) references usuarios(id)
);