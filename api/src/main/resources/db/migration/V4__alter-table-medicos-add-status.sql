alter table medicos add status tinyint not null;
update medicos set status = 1;
