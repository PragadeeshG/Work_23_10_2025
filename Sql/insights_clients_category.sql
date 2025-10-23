create table if not exists insights_clients_category(
insights_clients_cat_code varchar(255) not null,
insights_clients_cat_name varchar(255) null,
insights_clients_cat_description varchar(255) null,
insights_clients_cat_definition varchar(255) null,
authorizer_id bigint null,
owner varchar(255) null,
user_id varchar(255) null,
service_name_id bigint null,
creation_date varchar(255) null,
modified_date varchar(255) null,
constraint insights_clients_category_pk primary key(insights_clients_cat_code));