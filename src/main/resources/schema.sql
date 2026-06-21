CREATE TABLE IF NOT EXIST card(
card_id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
title varchar(100) NOT NULL,
description varchar(100) NOT NULL,
position int NOT NULL,
due_date date NOT NULL,
priority varchar(100) NOT NULL,
assigned_to_id int NOT NULL FOREIGN KEY,
list_id int NOT NULL FOREIGN KEY,
created_at date NOT NULL
);

CREATE TABLE IF NOT EXIST list(
list_id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
title varchar(100) NOT NULL,
position int NOT NULL,
board_id int NOT NULL FOREIGN KEY,
created_at date NOT NULL
);

CREATE TABLE IF NOT EXIST board(
board_id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
name varchar(100) NOT NULL,
user_id int NOT NULL FOREIGN KEY,
created_at date NOT NULL
);

CREATE TABLE IF NOT EXIST user(
user_id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
mail varchar(100) NOT NULL,
password varchar(100) NOT NULL
);