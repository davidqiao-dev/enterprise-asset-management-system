--  =====================================
--  Enterprise Asset Management System
--  V1 Initial Schema
--  =====================================

create table departments
(
    id          bigint primary key auto_increment,
    name        varchar(100) not null unique,
    description varchar(255),
    created_at  timestamp    not null default current_timestamp,
    updated_at  timestamp    not null default current_timestamp
        on update current_timestamp
);

create table users
(
    id            bigint auto_increment primary key,
    username      varchar(50)  not null unique,
    password      varchar(255) not null,
    full_name     varchar(100) not null,
    email         varchar(255) unique,
    enabled       boolean      not null default true,
    department_id bigint,
    created_at    timestamp    not null default current_timestamp,
    updated_at    timestamp    not null default current_timestamp
        on update current_timestamp,

    constraint fk_user_department
        foreign key (department_id)
            references departments (id)
);

create table roles
(
    id          bigint auto_increment primary key,
    name        varchar(50) not null unique,
    description varchar(255)
);

create table user_roles
(
    id      bigint primary key auto_increment,
    user_id bigint not null,
    role_id bigint not null,

    constraint uk_user_role
        unique (user_id, role_id),

    constraint fk_user_roles_user
        foreign key (user_id)
            references users (id)
            on delete cascade,

    constraint fk_user_roles_role
        foreign key (role_id)
            references roles (id)
            on delete cascade

);


create table asset_categories
(
    id          bigint primary key auto_increment,
    name        varchar(50) not null unique,
    description varchar(255)
);

create table assets
(
    id            bigint primary key auto_increment,
    asset_code    varchar(50)  not null unique,
    asset_name    varchar(100) not null,
    category_id   bigint       not null,
    department_id bigint,
    assignee_id   bigint,
    serial_number varchar(100),
    brand         varchar(100),
    model         varchar(100),
    purchase_date date,
    purchase_cost decimal(12, 2),
    status        varchar(30)  not null,
    location      varchar(255),
    remark        varchar(500),
    created_at    timestamp    not null default current_timestamp,
    updated_at    timestamp    not null default current_timestamp
        on update current_timestamp,

    constraint fk_asset_category
        foreign key (category_id)
            references asset_categories (id),

    constraint fk_asset_department
        foreign key (department_id)
            references departments (id)
);

create table asset_transactions
(
    id               bigint auto_increment primary key,
    asset_id         bigint      not null,
    user_id          bigint      not null,
    transaction_type varchar(30) not null,
    transaction_time timestamp   not null
        default current_timestamp,
    from_status      varchar(30),
    to_status        varchar(30) not null,
    purpose          varchar(200),
    remark           varchar(500),

    constraint fk_tx_asset
        foreign key (asset_id)
            references assets (id),

    constraint fk_tx_user
        foreign key (user_id)
            references users (id)
);


-- ========================================
-- indexes
-- ========================================

create index idx_users_username
    on users (username);

create index idx_users_email
    on users (email);

create index idx_assets_code
    on assets (asset_code);

create index idx_assets_name
    on assets (asset_name);

create index idx_assets_status
    on assets (status);

create index idx_assets_category
    on assets (category_id);

create index idx_assets_department
    on assets (department_id);

create index idx_tx_asset
    on asset_transactions (asset_id);

create index idx_tx_user
    on asset_transactions (user_id);

create index idx_tx_type
    on asset_transactions (transaction_type);

create index idx_tx_time
    on asset_transactions (transaction_time);
