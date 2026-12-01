create sequence channel_seq start with 1 increment by 50;
create sequence message_seq start with 1 increment by 50;
create table channel
(
    channel_id   bigint                      not null,
    created      timestamp(6) with time zone not null,
    external_key uuid                        not null unique,
    name         varchar(50)                 not null unique,
    description  varchar(255),
    primary key (channel_id)
);
create table message
(
    channel_id   bigint                      not null,
    id           bigint                      not null,
    stored       timestamp(6) with time zone not null unique,
    external_key uuid                        not null,
    content      varchar(255)                not null,
    sender       varchar(255)                not null,
    primary key (id)
);
create index IDXr0k6jlxfehrtcu8k2jaspyon3 on channel (created);
alter table if exists message
    add constraint FKiimr93ytmcuira5le0sldvvma foreign key (channel_id) references channel;
