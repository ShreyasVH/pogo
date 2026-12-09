-- !Ups

INSERT INTO `regions` (`name`) VALUES
("Hisui"),
("Paldea"),
("Unknown");

-- !Downs
DELETE FROM `regions` WHERE `name` IN ('Hisui', 'Paldea', 'Unknown');