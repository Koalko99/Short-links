create table short_url (
    id bigserial primary key,
    code varchar(16) not null unique,
    original_url text not null,
    created_at timestamp not null default now()
);