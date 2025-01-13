-- One admin user, named admin1 with passwor 4dm1n and authority admin
INSERT INTO authorities(id,authority) VALUES (1,'ADMIN');
INSERT INTO appusers(id,username,password,authority,online) VALUES (1,'admin1','$2a$10$nMmTWAhPTqXqLDJTag3prumFrAJpsYtroxf0ojesFYq0k4PmcbWUS',1,false);

-- Ten player users, named player1 with passwor 0wn3r
INSERT INTO authorities(id,authority) VALUES (2,'PLAYER');
INSERT INTO appusers(id,username,password,authority,online) VALUES (0,'Deleted User','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (-1,'*Deleted User*','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (-2,'[Deleted User]','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (-3,'-Deleted User-','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (-4,'/Deleted User/','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (-5,'~Deleted User~','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (-6,'"Deleted User"','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (-7,'Dave.','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);

INSERT INTO appusers(id,username,password,authority,online) VALUES (4,'player1','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (5,'player2','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (6,'player3','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (7,'player4','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (8,'player5','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (9,'player6','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,total_play_time,record_game_time,online) VALUES (10,'player7','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2, 299, 299,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (11,'player8','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (12,'player9','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (13,'player10','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (14,'josmorcor3','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (15,'bpp4634','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (16,'stm2621','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (17,'bbp9011', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (18,'mqv0326', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (19,'cks4123', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,false);
INSERT INTO appusers(id,username,password,authority,online) VALUES (20,'player0','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (21,'LuckyNacho','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (22,'Mamamendo','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (23,'Enri','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (24,'Nano','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (25,'Guisante','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (26,'Meowsky','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (27,'Forever_alone','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (28,'Random','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (29,'Odysseus','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);
INSERT INTO appusers(id,username,password,authority,total_play_time,record_game_time,online) VALUES (30,'Jon Snow','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,247,247,true);
INSERT INTO appusers(id,username,password,authority,total_play_time,record_game_time,online) VALUES (31,'Penelope','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,247,247,true);
INSERT INTO appusers(id,username,password,authority,total_play_time,record_game_time,online) VALUES (32,'the_ultimate_lifeform','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,105,71,true);
INSERT INTO appusers(id,username,password,authority,total_play_time,record_game_time,online) VALUES (33,'FastestHedgehogAlive','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,318,71,true);
INSERT INTO appusers(id,username,password,authority,online) VALUES (34,'player11','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2,true);


INSERT INTO appusers_friends(user_id,friends_id) VALUES (29,31), (31,29),
                                                        (28,4), (4,28),
                                                        (28,8), (8,28),
                                                        (28,10), (10,28);

INSERT INTO appusers_friend_requests(user_id,friend_requests_id) VALUES (14,19), (19,14);

--TODO: inventar nombres
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (1,'Basic experience',10,'https://cdn-icons-png.flaticon.com/512/5243/5243423.png','GAMES_PLAYED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (2,'Explorer',25,'https://cdn-icons-png.flaticon.com/512/603/603855.png','GAMES_PLAYED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (3,'Amateur',50,'https://cdn-icons-png.flaticon.com/256/3/3729.png','GAMES_PLAYED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (4,'An ace at games',1,'https://cdn-icons-png.flaticon.com/256/12425/12425552.png','VICTORIES');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (5,'King of the board',5,'https://cdn-icons-png.flaticon.com/256/5093/5093939.png','VICTORIES');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (6,'Professional',10,'https://cdn-icons-png.flaticon.com/256/686/686589.png','VICTORIES');
INSERT INTO achievements(id,name,threshold,metric) VALUES (7,'Expert',20,'VICTORIES');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (8,'Casual player',1800,'https://cdn-icons-png.flaticon.com/256/4961/4961762.png','TOTAL_PLAY_TIME');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (9,'Experienced player',3600,'https://cdn-icons-png.flaticon.com/256/190/190442.png','TOTAL_PLAY_TIME');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (10,'Too much free time',7200,'https://cdn-icons-png.flaticon.com/128/6335/6335657.png','TOTAL_PLAY_TIME');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (11,'Hurry up!',300,'https://cdn-icons-png.flaticon.com/256/284/284905.png','IN_GAME');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (12,'The sooner, the better',180,'https://cdn-icons-png.flaticon.com/256/55/55240.png','IN_GAME');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (13,'Gotta go fast!',60,'https://cdn-icons-png.flaticon.com/256/11104/11104141.png','IN_GAME');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (14,'Spectator',1,'https://cdn-icons-png.flaticon.com/256/3418/3418886.png','SPECTATOR');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (15,'Stalking matches',5,'https://cdn-icons-png.flaticon.com/256/4460/4460525.png','SPECTATOR');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (16,'The All-Seeing Eye',10,'https://cdn-icons-png.flaticon.com/256/17727/17727734.png','SPECTATOR');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (17,'Breaking the law',1,'https://cdn-icons-png.flaticon.com/256/4796/4796520.png','ENERGY_USED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (18,'Performing magic',5,'https://cdn-icons-png.flaticon.com/256/2919/2919803.png','ENERGY_USED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (19,'Its Super Effective!',10,'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTE972QxNYJ1htz45hUPn79zICQlD9XZvptFw&s','ENERGY_USED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (20,'Placeholders',10,'https://cdn-icons-png.flaticon.com/256/9590/9590094.png','CARDS_PLACED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (21,'Creating lines',50,'https://cdn-icons-png.flaticon.com/256/4207/4207230.png','CARDS_PLACED');
INSERT INTO achievements(id,name,threshold,badge_image,metric) VALUES (22,'Filling the board',100,'https://cdn-icons-png.flaticon.com/256/107/107617.png','CARDS_PLACED');

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (1,4,3,null,curdate()+curtime(),'Started match','BATTLEROYALE',2,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (2,6,8,null, null,'Match waiting','COOPERATIVE',0,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (3,21,6,null, null,'Match complete waiting','COOPERATIVE',0,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (4,34,4,null,null,'Match cooperative waiting','COOPERATIVE',0,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (5,27,4,null,null,'Feel free to join!','BATTLEROYALE',0,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (6,29,2,null,null,'I miss my wife :(','BATTLEROYALE',0,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (7,30,8,null,null,'Battle of the bastards','COOPERATIVE',0,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (8,32,8,'2025-01-07 17:01:33','2025-01-07 17:00:22','Escape from the city','BATTLEROYALE',3,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (9,32,4,'2025-01-07 17:02:44','2025-01-07 17:02:09','Live and learn','BATTLEROYALE',2,1);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (10,32,2,null,null,'1 VS 1','BATTLEROYALE',0,0);

INSERT INTO matches(id,creator_id,max_players,end_date,start_date,name,mode,round,turn)
    VALUES (11,30,4,'2025-01-07 20:06:48','2025-01-07 20:02:40','Crossover','COOPERATIVE',6,0);

INSERT INTO matches_players(match_id,players_id) VALUES (1,4);
INSERT INTO matches_players(match_id,players_id) VALUES (1,8);
INSERT INTO matches_players(match_id,players_id) VALUES (1,10);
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
INSERT INTO matches_players(match_id,players_id) VALUES (4,34);
INSERT INTO matches_players(match_id,players_id) VALUES (4,11);
INSERT INTO matches_players(match_id,players_id) VALUES (5,27);
INSERT INTO matches_players(match_id,players_id) VALUES (6,29);
INSERT INTO matches_players(match_id,players_id) VALUES (7,30);
INSERT INTO matches_players(match_id,players_id) VALUES (8,32);
INSERT INTO matches_players(match_id,players_id) VALUES (8,33);
INSERT INTO matches_players(match_id,players_id) VALUES (9,32);
INSERT INTO matches_players(match_id,players_id) VALUES (9,33);
INSERT INTO matches_players(match_id,players_id) VALUES (10,32);
INSERT INTO matches_players(match_id,players_id) VALUES (10,33);
INSERT INTO matches_players(match_id,players_id) VALUES (11,30);
INSERT INTO matches_players(match_id,players_id) VALUES (11,33);
INSERT INTO matches_players(match_id,players_id) VALUES (11,31);

INSERT INTO matches_match_guests(match_id,match_guests_id) VALUES (6,31), (6,28);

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

-- Datos para partidas empezada

INSERT INTO matches_winners(match_id,winners_id) VALUES (1,10);
INSERT INTO matches_winners(match_id,winners_id) VALUES (8,32);
INSERT INTO matches_winners(match_id,winners_id) VALUES (9,32);
INSERT INTO matches_winners(match_id,winners_id) VALUES (11,31);

INSERT INTO matches_match_order(match_id,match_order_id) VALUES (1,8), (1,10), (1,4),
                                                                (8,32), (8,33),
                                                                (9,32), (9,33),
                                                                (11,30), (11,31);

INSERT INTO matches_losers(match_id,losers_id) VALUES (8,33), (9,33),
                                                       (11, 33), (11,30);

INSERT INTO cards(id,match_id,player_id,raw_card_id) VALUES (4,1,4,1), (5,1,4,2), (6,1,4,3), (7,1,4,5), (19,1,4,5),
                                                            (9,1,8,1), (10,1,8,2), (11,1,8,3), (12,1,8,5), (21,1,8,5),
                                                            (14,1,10,1), (15,1,10,2), (16,1,10,3), (17,1,10,5), (22,1,10,5),

                                                            (29,8,32,6), (38,8,32,4), (39,8,32,6),
                                                            (32,8,33,1), (34,8,33,6), (35,8,33,7), (36,8,33,6), (37,8,33,3),

                                                            (44,9,32,7), (47,9,32,7), (52,9,32,1),
                                                            (43,9,33,3), (49,9,33,7), (51,9,33,1), (53,9,33,2),

                                                            (64,11,30,2), (89,11,30,8), (99,11,30,3),
                                                            (91,11,31,5), (92,11,31,4), (93,11,31,5), (96,11,31,3), (97,11,31,2),
                                                            (59,11,33,5), (67,11,33,6), (83,11,33,2);

INSERT INTO cards(id,match_id,player_id,raw_card_id,rotation,y,x,placed_date) VALUES (1,1,4,9,0,2,3,'2022-02-11 22:22:01'), (8,1,4,5,0,1,3,'2022-02-11 22:22:04'),
                                                                                     (2,1,8,9,1,3,4,'2022-02-11 22:22:02'), (13,1,8,8,1,3,5,'2022-02-11 22:22:05'),
                                                                                     (3,1,10,9,3,3,2,'2022-02-11 22:22:03'), (18,1,10,5,3,3,1,'2022-02-11 22:22:06'),
                                                                                     

                                                                                     (23,8,32,9,0,3,2,'2025-01-07 17:00:22'), (25,8,32,7,0,0,2,'2025-01-07 17:01:26'),
                                                                                     (26,8,32,3,1,0,3,'2025-01-07 17:01:31'), (27,8,32,5,0,0,2,'2025-01-07 17:00:48'),
                                                                                     (28,8,32,5,0,1,2,'2025-01-07 17:01:23'), (54,8,32,2,2,1,3,'2025-01-07 17:01:33'),

                                                                                     (24,8,33,9,0,3,4,'2025-01-07 17:00:22'), (30,8,33,2,0,1,4,'2025-01-07 17:01:10'),
                                                                                     (31,8,33,4,0,0,4,'2025-01-07 17:01:12'), (33,8,33,8,0,2,4,'2025-01-07 17:01:05'),


                                                                                     (40,9,32,9,0,3,2,'2025-01-07 17:02:09'), (42,9,32,7,0,0,2,'2025-01-07 17:02:38'),
                                                                                     (45,9,32,8,0,2,2,'2025-01-07 17:02:16'), (46,9,32,8,0,1,2,'2025-01-07 17:02:36'),
                                                                                     (41,9,33,9,0,3,4,'2025-01-07 17:02:09'), (48,9,33,2,3,2,3,'2025-01-07 17:02:44'),
                                                                                     (50,9,33,1,0,2,4,'2025-01-07 17:02:31'),


                                                                                     (55,11,30,9,0,2,3,'2025-01-07 20:02:40'), (63,11,30,8,0,1,3,'2025-01-07 20:02:48'),
                                                                                     (62,11,30,7,3,1,2,'2025-01-07 20:03:18'), (61,11,30,2,2,2,2,'2025-01-07 20:03:20'),
                                                                                     (82,11,30,6,0,0,2,'2025-01-07 20:04:23'), (81,11,30,8,3,0,1,'2025-01-07 20:04:26'),
                                                                                     (58,11,30,5,2,1,1,'2025-01-07 20:05:43'), (78,11,30,1,2,2,1,'2025-01-07 20:05:50'),
                                                                                     (90,11,30,1,3,2,0,'2025-01-07 20:06:29'), (95,11,30,8,3,2,6,'2025-01-07 20:06:34'),
                                                                                     (94,11,30,2,3,2,5,'2025-01-07 20:06:45'), (98,11,30,2,3,2,4,'2025-01-07 20:06:47'),

                                                                                     (57,11,31,9,1,3,4,'2025-01-07 20:02:40'), (75,11,31,7,1,3,5,'2025-01-07 20:03:00'),
                                                                                     (77,11,31,6,2,4,5,'2025-01-07 20:03:49'), (76,11,31,3,1,4,6,'2025-01-07 20:03:54'),
                                                                                     (74,11,31,2,2,5,6,'2025-01-07 20:04:03'), (86,11,31,8,2,6,6,'2025-01-07 20:04:05'),
                                                                                     (85,11,31,6,1,6,0,'2025-01-07 20:05:21'), (73,11,31,6,1,6,1,'2025-01-07 20:05:25'),
                                                                                     (87,11,31,4,1,6,2,'2025-01-07 20:05:28'), (88,11,31,3,0,5,2,'2025-01-07 20:06:11'),
                                                                                     (80,11,31,3,1,5,3,'2025-01-07 20:06:16'),

                                                                                     (56,11,33,9,3,3,2,'2025-01-07 20:02:40'), (65,11,33,8,3,3,1,'2025-01-07 20:02:53'),
                                                                                     (66,11,33,6,2,4,1,'2025-01-07 20:03:36'), (79,11,33,1,1,4,2,'2025-01-07 20:03:39'),
                                                                                     (84,11,33,4,1,4,3,'2025-01-07 20:04:44'), (68,11,33,4,0,3,3,'2025-01-07 20:04:46');



INSERT INTO states(id, energy, player_id, match_id, has_reloaded_hand) VALUES   (1, 3, 4, 1, false),
                                                                                (3, 3, 10, 1, false);

INSERT INTO states(id, energy, player_id, match_id, has_reloaded_hand, start_time) VALUES   (2, 3, 8, 1, false, curdate()+curtime()),
                                                                                            (4, 3, 32, 8, true, '2025-01-07 17:01:26'),
                                                                                            (5, 3, 33, 8, true, '2025-01-07 17:01:05'),
                                                                                            (6, 3, 32, 9, false, '2025-01-07 17:02:31'),
                                                                                            (7, 3, 33, 9, false, '2025-01-07 17:02:39'),
                                                                                            (8, 1, 30, 11, false, '2025-01-07 20:06:34'),
                                                                                            (9, 3, 33, 11, false, '2025-01-07 20:04:26'),
                                                                                            (10, 2, 31, 11, true, '2025-01-07 20:05:50');