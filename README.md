```

CREATE TABLE departments (
 	no bigint NOT NULL GENERATED ALWAYS AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1),
    id uuid,
    name VARCHAR(100) NOT NULL,
    p_id uuid, 
	status integer DEFAULT 1,
    created_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    created_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    updated_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    updated_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);

/*
insert into departments (id,name) values (gen_random_uuid(), 'Admin');	-- 5884898e-87cc-41f7-93fc-815301bcb1b0
insert into departments (id,name) values (gen_random_uuid(), 'Guest');	-- c987da37-18a8-4a95-b6fa-6621a9185853


insert into users(id, username, full_name, email, password, department_id) 
values (gen_random_uuid(), 'admin','Administrator', 'admin@vngis.net','admin','5884898e-87cc-41f7-93fc-815301bcb1b0'::UUID); -- 0e928ef9-7971-4c34-80cd-ae85e9e9d172



insert into menus (id,name,url) values 
(gen_random_uuid(), 'Trang chủ','/'),			"79ae0ab4-405c-4875-aa06-6b214d0b4774"
(gen_random_uuid(), 'Bản đồ','/map'),			"275ab3be-bbe1-49c4-8088-eef598e3dfa3"
(gen_random_uuid(), 'Dữ liệu','/data'),			"dd866845-0e2c-4865-8045-00f33b7c26fa"
(gen_random_uuid(), 'Báo cáo','/report'),		"9d36894f-5ebf-4ed2-9434-91aa6756a0c7"
(gen_random_uuid(), 'Liên hệ','/contact');		"1423d1e5-e546-4021-9f01-6d2507f4c8f2"

insert into roles(id, name) values (gen_random_uuid(), 'Admin');	-- f3f6e0ae-1df7-4815-b06a-3fc1d01173dd

insert into user_roles (user_id, role_id) values ('0e928ef9-7971-4c34-80cd-ae85e9e9d172','f3f6e0ae-1df7-4815-b06a-3fc1d01173dd');


insert into role_menus (role_id,menu_id) values 
('f3f6e0ae-1df7-4815-b06a-3fc1d01173dd','79ae0ab4-405c-4875-aa06-6b214d0b4774'),
('f3f6e0ae-1df7-4815-b06a-3fc1d01173dd','275ab3be-bbe1-49c4-8088-eef598e3dfa3'),
('f3f6e0ae-1df7-4815-b06a-3fc1d01173dd','dd866845-0e2c-4865-8045-00f33b7c26fa'),
('f3f6e0ae-1df7-4815-b06a-3fc1d01173dd','9d36894f-5ebf-4ed2-9434-91aa6756a0c7'),
('f3f6e0ae-1df7-4815-b06a-3fc1d01173dd','1423d1e5-e546-4021-9f01-6d2507f4c8f2');

*/


CREATE TABLE role_menus (
    role_id uuid,
    menu_id uuid,
    can_view BOOLEAN DEFAULT TRUE,
    can_create BOOLEAN DEFAULT TRUE,
    can_edit BOOLEAN DEFAULT TRUE,
    can_delete BOOLEAN DEFAULT TRUE
);



-- Bảng người dùng
CREATE TABLE users (
	no bigint NOT NULL GENERATED ALWAYS AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1),
    id uuid,
    username VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password TEXT NOT NULL,
    department_id uuid,
   	status integer DEFAULT 1,
    created_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    created_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    updated_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    updated_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);




-- Bảng menu chức năng
CREATE TABLE menus (
	no bigint NOT NULL GENERATED ALWAYS AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1),
    id uuid,
    name VARCHAR(100) NOT NULL,
    url VARCHAR(255),
    p_id uuid,
   	status integer DEFAULT 1,
    created_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    created_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    updated_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    updated_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);

-- Bảng nhóm quyền
CREATE TABLE roles (
	no bigint NOT NULL GENERATED ALWAYS AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1),
    id uuid,
    name VARCHAR(50) UNIQUE NOT NULL,
    description TEXT,
   	status integer DEFAULT 1,
    created_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    created_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    updated_by character varying(100) COLLATE pg_catalog."default" DEFAULT 'System'::character varying,
    updated_date timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);

-- Liên kết người dùng - nhóm quyền
CREATE TABLE user_roles (
    user_id uuid,
    role_id uuid
);

-- Liên kết nhóm quyền - menu chức năng
CREATE TABLE role_menus (
    role_id uuid,
    menu_id uuid,
    can_view BOOLEAN DEFAULT TRUE,
    can_create BOOLEAN DEFAULT TRUE,
    can_edit BOOLEAN DEFAULT TRUE,
    can_delete BOOLEAN DEFAULT TRUE
);


```