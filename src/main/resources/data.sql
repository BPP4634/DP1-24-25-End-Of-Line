-- One admin user, named admin1 with passwor 4dm1n and authority admin
INSERT INTO authorities(id,authority) VALUES (1,'ADMIN');
INSERT INTO appusers(id,username,password,authority) VALUES (1,'admin1','$2a$10$nMmTWAhPTqXqLDJTag3prumFrAJpsYtroxf0ojesFYq0k4PmcbWUS',1);

-- Ten player users, named player1 with passwor 0wn3r
INSERT INTO authorities(id,authority) VALUES (2,'PLAYER');
INSERT INTO appusers(id,username,password,authority) VALUES (4,'player1','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (5,'player2','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (6,'player3','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (7,'player4','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (8,'player5','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (9,'player6','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (10,'player7','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (11,'player8','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (12,'player9','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (13,'player10','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (14,'josmorcor3','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (15,'bpp4634','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (16,'stm2621','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (17,'bbp9011', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 2);
INSERT INTO appusers(id,username,password,authority) VALUES (18,'mqv0326', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 2);
INSERT INTO appusers(id,username,password,authority) VALUES (19,'cks4123', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 2);
INSERT INTO appusers(id,username,password,authority) VALUES (20,'player0','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (21,'LuckyNacho','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (22,'Mamamendo','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (23,'Enri','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (24,'Nano','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (25,'Guisante','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (26,'Meowsky','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (27,'Forever_alone','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (28,'Random','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (29,'Odysseus','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (30,'Jon Snow','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (31,'Penelope','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (32,'the_ultimate_lifeform','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (33,'FastestHedgehogAlive','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);

INSERT INTO appusers_friends(user_id,friends_id) VALUES (29,31), (31,29);

INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (1,'Experiencia basica','Juega 10 partidas o mas',10.0,'https://cdn-icons-png.flaticon.com/512/5243/5243423.png','GAMES_PLAYED');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (2,'Explorador','Juega 25 partidas o mas',25.0,'https://cdn-icons-png.flaticon.com/512/603/603855.png','GAMES_PLAYED');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (3,'El as del juego','Gana en una partida de un solo jugador',10.0,'https://cdn-icons-png.flaticon.com/256/12425/12425552.png','VICTORIES');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (4,'El rey del tablero','Gana en una partida en multijugador',10.0,'https://cdn-icons-png.flaticon.com/256/5093/5093939.png','VICTORIES');
INSERT INTO achievements(id,name,description,threshold,metric) VALUES (5,'Experto','Gana 20 partidas o mas',20.0,'VICTORIES');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (6,'Gotta go fast!','Termina una partida en menos de 5 minutos',15.0,'https://cdn-icons-png.flaticon.com/256/11104/11104141.png','TOTAL_PLAY_TIME');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (7,'AFK','Permanece en la pantalla de elegir partida durante 10 minutos',0.1,'https://cdn-icons-png.flaticon.com/256/10097/10097645.png','TOTAL_PLAY_TIME');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (8,'El ojo que todo lo ve','Visualiza una partida como espectador',5.0,'https://cdn-icons-png.flaticon.com/256/17727/17727734.png','SPECTATOR');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (9,'Its Super Effective!','Gana una partida usando 3 veces el mismo potenciador',10.0,'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTE972QxNYJ1htz45hUPn79zICQlD9XZvptFw&s','IN_GAME');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (10,'Nevermind','Gana una partida sin usar potenciadores',20.0,'https://seeklogo.com/images/N/nirvana-logo-7F1DF5AC2E-seeklogo.com.png','IN_GAME');
INSERT INTO achievements(id,name,description,threshold,badge_image,metric) VALUES (11,'TEAM KILL!','Haz que todos los jugadores rivales(minimo 3) en una partida battle royale pierdan por chocarse con tu linea',40.0,'https://a.thumbs.redditmedia.com/n82C6vrtXGUhVHW-7RDQd-b1x0UBCLBlbIlf3ay35D0.png','IN_GAME');

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (1,4,3,null,null,'2024-11-07','Partida empezada','BATTLEROYALE',2,0,true);

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (2,6,8,null,null, null,'Partida esperando','COOPERATIVE',0,0,true);

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (3,21,6,null,null, null,'Partida completa esperando','COOPERATIVE',0,0,true);

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (4,10,3,null,'2024-11-08', '2024-11-07','Partida terminada','BATTLEROYALE',8,1,true);

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (5,27,4,null,null, null,'Feel free to join!','BATTLEROYALE',0,0,true);

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (6,29,2,null,null, null,'I miss my wife :(','BATTLEROYALE',0,0,false);

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (7,30,8,null,null, null,'Battle of the bastards','COOPERATIVE',0,0,true);

INSERT INTO matches(id,creator_id,max_players,winner_id,end_date,start_date,name,mode,round,turn,is_open_to_all)
    VALUES (8,32,8,null,null, null,'1 VS 1','BATTLEROYALE',0,0,true);

INSERT INTO matches_players(match_id,players_id) VALUES (1,4);
INSERT INTO matches_players(match_id,players_id) VALUES (1,8);
INSERT INTO matches_players(match_id,players_id) VALUES (1,28);
INSERT INTO matches_players(match_id,players_id) VALUES (2,6);
INSERT INTO matches_players(match_id,players_id) VALUES (2,20);
INSERT INTO matches_players(match_id,players_id) VALUES (2,5);
INSERT INTO matches_players(match_id,players_id) VALUES (2,7);
INSERT INTO matches_players(match_id,players_id) VALUES (2,9);
INSERT INTO matches_players(match_id,players_id) VALUES (2,12);
INSERT INTO matches_players(match_id,players_id) VALUES (2,13);
INSERT INTO matches_players(match_id,players_id) VALUES (3,21);
INSERT INTO matches_players(match_id,players_id) VALUES (3,22);
INSERT INTO matches_players(match_id,players_id) VALUES (3,23);
INSERT INTO matches_players(match_id,players_id) VALUES (3,24);
INSERT INTO matches_players(match_id,players_id) VALUES (3,25);
INSERT INTO matches_players(match_id,players_id) VALUES (3,26);
INSERT INTO matches_players(match_id,players_id) VALUES (4,10);
INSERT INTO matches_players(match_id,players_id) VALUES (4,11);
INSERT INTO matches_players(match_id,players_id) VALUES (5,27);
INSERT INTO matches_players(match_id,players_id) VALUES (6,29);
INSERT INTO matches_players(match_id,players_id) VALUES (7,30);
INSERT INTO matches_players(match_id,players_id) VALUES (8,32);
INSERT INTO matches_players(match_id,players_id) VALUES (8,33);

INSERT INTO matches_match_guests(match_id,match_guests_id) VALUES (6,31);


/* 0 equivale a Norte, 1 equivale a Este, 2 equivale a Sur y 3 equivale a Oeste */

-- Carta 0
INSERT INTO raw_cards(id,valor,outputs) VALUES (1,0, ARRAY[0,1,3]);
-- Carta 1
INSERT INTO raw_cards(id,valor,outputs) VALUES (2,1,ARRAY[0]);
-- Carta 2a
INSERT INTO raw_cards(id,valor,outputs) VALUES (3,2, ARRAY[1]);
-- Carta 2b
INSERT INTO raw_cards(id,valor,outputs) VALUES (4,2,ARRAY[3]);
-- Carta 3a
INSERT INTO raw_cards(id,valor,outputs) VALUES (5,3,ARRAY[0,1]);
-- Carta 3b
INSERT INTO raw_cards(id,valor,outputs) VALUES (6,3,ARRAY[0,3]);
-- Carta 4
INSERT INTO raw_cards(id,valor,outputs) VALUES (7,4,ARRAY[1,3]);
-- Carta 5
INSERT INTO raw_cards(id,valor,outputs) VALUES (8,5,ARRAY[0,1,3]);
-- Carta inicial
INSERT INTO raw_cards(id,valor,outputs) VALUES (9,null,ARRAY[0]);

-- Datos para partida empezada

INSERT INTO matches_match_order(match_id,match_order_id) VALUES (1,8), (1,28), (1,4);

INSERT INTO cards(id,match_id,player_id,raw_card_id) VALUES (4,1,4,1), (5,1,4,2), (6,1,4,3), (7,1,4,5), (19,1,4,5),
                                                            (9,1,8,1), (10,1,8,2), (11,1,8,3), (12,1,8,5), (21,1,8,5),
                                                            (14,1,28,1), (15,1,28,2), (16,1,28,3), (17,1,28,5), (22,1,28,5);
INSERT INTO cards(id,match_id,player_id,raw_card_id,rotation,y,x,placed_date) VALUES (1,1,4,9,0,2,3,'2022-02-11 22:22:01'), (8,1,4,5,0,1,3,'2022-02-11 22:22:04'),
                                                                                     (2,1,8,9,1,3,4,'2022-02-11 22:22:02'), (13,1,8,8,1,3,5,'2022-02-11 22:22:05'),
                                                                                     (3,1,28,9,3,3,2,'2022-02-11 22:22:03'), (18,1,28,5,3,3,1,'2022-02-11 22:22:06');

INSERT INTO states(id, energy, player_id, match_id) VALUES (1, 1, 4, 1);
INSERT INTO states(id, energy, player_id, match_id) VALUES (2, 1, 8, 1);
INSERT INTO states(id, energy, player_id, match_id) VALUES (3, 1, 28, 1);