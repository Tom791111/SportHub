DROP DATABASE IF EXISTS basketball_v4_db;
CREATE DATABASE basketball_v4_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE basketball_v4_db;
CREATE TABLE members(id INT PRIMARY KEY AUTO_INCREMENT,account VARCHAR(50) UNIQUE NOT NULL,password VARCHAR(100) NOT NULL,name VARCHAR(80) NOT NULL,role VARCHAR(20) DEFAULT 'USER',city VARCHAR(30),level VARCHAR(20),position VARCHAR(30),status VARCHAR(20) DEFAULT '啟用',height_cm INT DEFAULT 0,weight_kg INT DEFAULT 0,hand VARCHAR(20) DEFAULT '右手',favorite_mode VARCHAR(30) DEFAULT '3v3 / 5v5',play_style VARCHAR(30) DEFAULT '團隊配合',bio TEXT,rating DECIMAL(3,1) DEFAULT 4.8,win_rate DECIMAL(5,1) DEFAULT 50.0,xp INT DEFAULT 1200,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
CREATE TABLE courts(id INT PRIMARY KEY AUTO_INCREMENT,city VARCHAR(30),name VARCHAR(120),address VARCHAR(255),type VARCHAR(20),capacity INT,status VARCHAR(20),map_url VARCHAR(500),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,INDEX idx_court_city(city),INDEX idx_court_type(type));
CREATE TABLE game_posts(id INT PRIMARY KEY AUTO_INCREMENT,court_id INT,host_member_id INT,city VARCHAR(30),court_name VARCHAR(120),title VARCHAR(150),game_date DATE,time_slot VARCHAR(30),game_type VARCHAR(30),level VARCHAR(20),gender_limit VARCHAR(20),need_players INT,joined_players INT DEFAULT 0,status VARCHAR(20),note TEXT,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,INDEX idx_game_city(city),INDEX idx_game_date(game_date),FOREIGN KEY(court_id) REFERENCES courts(id) ON DELETE SET NULL,FOREIGN KEY(host_member_id) REFERENCES members(id) ON DELETE SET NULL);
CREATE TABLE game_applications(id INT PRIMARY KEY AUTO_INCREMENT,game_id INT,member_id INT,message VARCHAR(255),status VARCHAR(20),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,UNIQUE KEY uk_game_member(game_id,member_id),FOREIGN KEY(game_id) REFERENCES game_posts(id) ON DELETE CASCADE,FOREIGN KEY(member_id) REFERENCES members(id) ON DELETE CASCADE);
CREATE TABLE notifications(id INT PRIMARY KEY AUTO_INCREMENT,member_id INT,title VARCHAR(100),content VARCHAR(255),status VARCHAR(20),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,FOREIGN KEY(member_id) REFERENCES members(id) ON DELETE CASCADE);
CREATE TABLE favorites(id INT PRIMARY KEY AUTO_INCREMENT,member_id INT,target_type VARCHAR(30),target_id INT,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
CREATE TABLE reviews(id INT PRIMARY KEY AUTO_INCREMENT,game_id INT,from_member_id INT,to_member_id INT,rating INT,comment VARCHAR(255),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
CREATE TABLE reports(id INT PRIMARY KEY AUTO_INCREMENT,member_id INT,target_type VARCHAR(30),target_id INT,reason VARCHAR(255),status VARCHAR(20) DEFAULT '待處理',created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
INSERT INTO members(account,password,name,role,city,level,position,status,height_cm,weight_kg,hand,favorite_mode,play_style,bio,rating,win_rate,xp) VALUES
('admin','1234','平台管理員','ADMIN','臺北市','高階','PG 控球','啟用',180,76,'右手','3v3 / 5v5','組織控場','SportHub Taiwan 平台管理員，負責球場、球局與會員管理。',4.9,72,3200),
('user','1234','測試球員','USER','新北市','中階','SG 得分','啟用',175,70,'右手','3v3 / 5v5','外線射手','平日晚上與週末喜歡參加台北、新北球局。',4.8,68,2450),
('cody','1234','Cody Player','USER','臺中市','初階','SF 小前鋒','啟用',172,68,'左手','3v3','速度切入','喜歡戶外球場與輕鬆友善的球局。',4.7,58,1850);
INSERT INTO courts(city,name,address,type,capacity,status,map_url) VALUES
('臺北市','和平籃球館','臺北市大安區敦南街','室內',24,'開放','https://www.google.com/maps/search/和平籃球館'),('臺北市','青年公園籃球場','臺北市萬華區水源路','戶外',20,'開放','https://www.google.com/maps/search/青年公園籃球場'),('新北市','新店陽光運動公園','新北市新店區安業街','戶外',18,'開放','https://www.google.com/maps/search/新店陽光運動公園籃球場'),('新北市','板橋運動中心','新北市板橋區英士路','室內',24,'開放','https://www.google.com/maps/search/板橋運動中心籃球場'),('桃園市','桃園市立體育館','桃園市桃園區三民路','室內',24,'開放','https://www.google.com/maps/search/桃園市立體育館籃球'),('臺中市','北區國民運動中心','臺中市北區崇德路','室內',24,'開放','https://www.google.com/maps/search/臺中市北區國民運動中心'),('高雄市','高雄巨蛋戶外球場','高雄市左營區博愛二路','戶外',22,'開放','https://www.google.com/maps/search/高雄巨蛋籃球場'),('花蓮縣','花蓮中正體育館','花蓮縣花蓮市公園路','室內',20,'開放','https://www.google.com/maps/search/花蓮中正體育館');
INSERT INTO game_posts(court_id,host_member_id,city,court_name,title,game_date,time_slot,game_type,level,gender_limit,need_players,joined_players,status,note) VALUES
(1,1,'臺北市','和平籃球館','今晚缺 3 人 3v3','2026-07-06','18:00-20:00','3v3','中階','不限',3,1,'徵人中','歡迎準時球友'),(3,2,'新北市','新店陽光運動公園','週末戶外 5v5','2026-07-07','16:00-18:00','5v5','初階','不限',5,5,'已滿','額滿可候補');
INSERT INTO game_applications(game_id,member_id,message,status) VALUES(1,2,'我可以加入','已加入'),(2,3,'候補看看','候補');
INSERT INTO notifications(member_id,title,content,status) VALUES(1,'系統上線','Final v3.0 Enterprise Edition 已建立','未讀'),(2,'報名成功','你已加入今晚 3v3 球局','未讀');

-- =========================================================
-- Final v5.0 optional platform tables: favorites / chat / check-in
-- =========================================================
CREATE TABLE IF NOT EXISTS favorite_courts (
  id INT AUTO_INCREMENT PRIMARY KEY,
  member_id INT NOT NULL,
  court_id INT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_favorite_court(member_id, court_id)
);

CREATE TABLE IF NOT EXISTS favorite_games (
  id INT AUTO_INCREMENT PRIMARY KEY,
  member_id INT NOT NULL,
  game_id INT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_favorite_game(member_id, game_id)
);

CREATE TABLE IF NOT EXISTS chat_messages (
  id INT AUTO_INCREMENT PRIMARY KEY,
  game_id INT NOT NULL,
  member_id INT NOT NULL,
  message VARCHAR(500) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_chat_game(game_id)
);

CREATE TABLE IF NOT EXISTS checkins (
  id INT AUTO_INCREMENT PRIMARY KEY,
  game_id INT NOT NULL,
  member_id INT NOT NULL,
  checkin_code VARCHAR(50),
  status VARCHAR(20) DEFAULT '已報到',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_checkin(game_id, member_id)
);
