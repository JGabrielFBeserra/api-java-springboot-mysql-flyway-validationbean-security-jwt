alter table pacientes add status tinyint not null;
update pacientes set status = 1;
