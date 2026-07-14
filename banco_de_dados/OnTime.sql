create database ProjetoJava;
use ProjetoJava;

create table usuario(

cpf varchar(11) not null primary key,
nome varchar(200) not null,
email varchar(200) not null,
celular varchar(11)not null,
senha varchar(200)not null,
Pin int (6) not null,
moedas int not null Default 0
);

create table login(

id_login int primary key auto_increment,
cpf_l varchar(11),
senha varchar(1000)

);

create table tarefas (

id_tarefa int primary key auto_increment,
Titulo_tarefa varchar(200) not null,
tempoM int not null,
moeda int not null,
id_class_tarefa int,
cpf_criador varchar(11) not null,
constraint fk_cpf foreign key (cpf_criador) references usuario(cpf) on delete cascade,
constraint fk_class_tarefa foreign key (id_class_tarefa) references classificacao(id_classificacao) on delete set null
);

create table classificacao (

id_classificacao int primary key auto_increment,
nome_class varchar(200) not null,
cpf_criador varchar(200) not null,
CONSTRAINT fk_class_usuario FOREIGN KEY (cpf_criador) REFERENCES usuario(cpf) ON DELETE CASCADE

);

create table pokemon (
id_pkm int primary key auto_increment,
id_Dex int,
nome varchar(300) not null,
altura double,
peso double,
tipo1 varchar(100),
tipo2 varchar(100),
sprite_url VARCHAR(255),
icon_url VARCHAR(255),
descr text,
cpf_treinador varchar(11) not null,
constraint fk_cpf_treinador foreign key (cpf_treinador) references usuario(cpf) on delete cascade
);


/*--------------------------------------------------------------------*/
-- Triggers para usuario

DELIMITER //

CREATE TRIGGER login_usuario
AFTER INSERT ON usuario
FOR EACH ROW
BEGIN
    INSERT INTO login (cpf_l, senha)
    VALUES (NEW.cpf, NEW.senha);
END;
//
DELIMITER ;


DELIMITER //
CREATE TRIGGER login_Update_usuario
AFTER UPDATE ON usuario
FOR EACH ROW
BEGIN
    UPDATE login
    SET 
        cpf_l = NEW.cpf,
        senha = NEW.senha
    WHERE cpf_l = OLD.cpf;
END;
//
DELIMITER ;

DELIMITER //
CREATE TRIGGER login_Delete_usuario
AFTER DELETE ON usuario
FOR EACH ROW 
BEGIN
    DELETE FROM login
    WHERE cpf_l = OLD.cpf;
END;
//
DELIMITER ;

/*--------------------------------------------------------------------*/




