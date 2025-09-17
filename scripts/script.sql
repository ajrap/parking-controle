delete from public.tb_users_roles;
delete from public.tb_user;
delete from public.tb_role;


insert into public.tb_user values ('094db7c7-a093-4ddc-af57-6b19ee1629f7','$2a$10$IlAr/9k.QhnxS1iJdQvfO.qCLmPuHfO2Y794/IfvOTv6VYmSEAyeG','pedro');
insert into public.tb_user values ('c78231a7-259a-4279-922b-88efc3a4b223','$2a$10$IlAr/9k.QhnxS1iJdQvfO.qCLmPuHfO2Y794/IfvOTv6VYmSEAyeG','joao');

insert into public.tb_role values('3a73f87f-2df0-4fba-84c5-6f05e5c65d76', 'ROLE_USER');
insert into public.tb_role values('b9cf8f39-b4b3-453e-aa6e-4b4754a5b816', 'ROLE_ADMIN');


insert into public.tb_users_roles values ('c78231a7-259a-4279-922b-88efc3a4b223','b9cf8f39-b4b3-453e-aa6e-4b4754a5b816');
insert into public.tb_users_roles values ('094db7c7-a093-4ddc-af57-6b19ee1629f7','3a73f87f-2df0-4fba-84c5-6f05e5c65d76');
insert into public.tb_users_roles values ('c78231a7-259a-4279-922b-88efc3a4b223','3a73f87f-2df0-4fba-84c5-6f05e5c65d76');


select users.id, users.username, roles.role_id, roles.role_name 
  from public.tb_user users, 
       public.tb_role roles, 
	   public.tb_users_roles users_roles
 where users.id = users_roles.user_id
   and roles.role_id = users_roles.role_id
