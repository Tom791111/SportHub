package util;

import exception.AppException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

public class DBUtil {
    private static final String CONFIG_NAME = "db.properties";
    private static final File CONFIG_DIR = new File("config");
    private static final File EXTERNAL_CONFIG = new File(CONFIG_DIR, CONFIG_NAME);
    private static boolean checked = false;

    public static Connection getConnection() {
        try {
            Properties p = loadProperties();
            String driver = required(p, "driver");
            String url = required(p, "url");
            String username = required(p, "username");
            String password = p.getProperty("password", "");
            Class.forName(driver);
            try {
                Connection c = DriverManager.getConnection(url, username, password);
                ensureReady(c);
                return c;
            } catch (Exception first) {
                // JAR 常見問題：資料庫尚未建立。這裡會自動建立 DB 與預設 admin/user。
                if (isUnknownDatabase(first)) {
                    createDatabaseIfMissing(url, username, password);
                    Connection c = DriverManager.getConnection(url, username, password);
                    ensureReady(c);
                    return c;
                }
                throw first;
            }
        } catch (AppException e) {
            throw e;
        } catch (Exception e) {
            throw new AppException("資料庫連線失敗：" + rootMessage(e) + "\n請確認 MySQL 已啟動、db.properties 帳密正確，並使用 Maven package 產生含 MySQL Driver 的 JAR。", e);
        }
    }

    private static Properties loadProperties() {
        Properties p = new Properties();
        try (InputStream in = openConfig()) {
            if (in == null) {
                createDefaultExternalConfig();
                try (InputStream externalIn = new FileInputStream(EXTERNAL_CONFIG)) {
                    p.load(externalIn);
                }
                return p;
            }
            p.load(in);
            return p;
        } catch (AppException e) {
            throw e;
        } catch (Exception e) {
            throw new AppException("讀取 db.properties 失敗：" + e.getMessage(), e);
        }
    }

    private static InputStream openConfig() throws Exception {
        // v6.0 Stable：優先讀 JAR 同層 config/db.properties，方便匯出 JAR/EXE 後仍可修改設定。
        if (EXTERNAL_CONFIG.exists()) return new FileInputStream(EXTERNAL_CONFIG);
        File legacy = new File(CONFIG_NAME);
        if (legacy.exists()) return new FileInputStream(legacy);
        InputStream in = DBUtil.class.getClassLoader().getResourceAsStream(CONFIG_NAME);
        if (in != null) return in;
        return null;
    }

    private static void createDefaultExternalConfig() {
        try {
            if (!CONFIG_DIR.exists()) CONFIG_DIR.mkdirs();
            if (EXTERNAL_CONFIG.exists()) return;
            Properties p = new Properties();
            p.setProperty("driver", "com.mysql.cj.jdbc.Driver");
            p.setProperty("url", "jdbc:mysql://localhost:3306/basketball_v6_db?useSSL=false&serverTimezone=Asia/Taipei&allowPublicKeyRetrieval=true&characterEncoding=utf8");
            p.setProperty("username", "root");
            p.setProperty("password", "1234");
            try (FileOutputStream out = new FileOutputStream(EXTERNAL_CONFIG)) {
                p.store(out, "SportHub Taiwan v6.0 database config. Edit this file if MySQL account/password is different.");
            }
        } catch (Exception e) {
            throw new AppException("第一次啟動時無法建立 config/db.properties：" + rootMessage(e), e);
        }
    }

    public static File getExternalConfigFile() { return EXTERNAL_CONFIG; }

    public static void saveExternalConfig(String url, String username, String password) {
        try {
            if (!CONFIG_DIR.exists()) CONFIG_DIR.mkdirs();
            Properties p = new Properties();
            p.setProperty("driver", "com.mysql.cj.jdbc.Driver");
            p.setProperty("url", url);
            p.setProperty("username", username);
            p.setProperty("password", password == null ? "" : password);
            try (FileOutputStream out = new FileOutputStream(EXTERNAL_CONFIG)) {
                p.store(out, "SportHub Taiwan v6.0 database config");
            }
            checked = false;
        } catch (Exception e) {
            throw new AppException("儲存資料庫設定失敗：" + rootMessage(e), e);
        }
    }

    private static void createDatabaseIfMissing(String url, String username, String password) throws Exception {
        String dbName = parseDbName(url);
        String serverUrl = removeDbName(url);
        try (Connection c = DriverManager.getConnection(serverUrl, username, password);
             Statement st = c.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + dbName + " DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        }
    }

    private static synchronized void ensureReady(Connection c) {
        if (checked) return;
        try (Statement st = c.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS members(" +
                    "id INT PRIMARY KEY AUTO_INCREMENT," +
                    "account VARCHAR(50) UNIQUE NOT NULL," +
                    "password VARCHAR(100) NOT NULL," +
                    "name VARCHAR(80) NOT NULL," +
                    "role VARCHAR(20) DEFAULT 'USER'," +
                    "city VARCHAR(30),level VARCHAR(20),position VARCHAR(30),status VARCHAR(20) DEFAULT '啟用'," +
                    "height_cm INT DEFAULT 0,weight_kg INT DEFAULT 0,hand VARCHAR(20) DEFAULT '右手'," +
                    "favorite_mode VARCHAR(30) DEFAULT '3v3 / 5v5',play_style VARCHAR(30) DEFAULT '團隊配合'," +
                    "bio TEXT,rating DECIMAL(3,1) DEFAULT 4.8,win_rate DECIMAL(5,1) DEFAULT 50.0,xp INT DEFAULT 1200," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS courts(" +
                    "id INT PRIMARY KEY AUTO_INCREMENT,city VARCHAR(30),name VARCHAR(120),address VARCHAR(255)," +
                    "type VARCHAR(20),capacity INT,status VARCHAR(20),map_url VARCHAR(500),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS game_posts(" +
                    "id INT PRIMARY KEY AUTO_INCREMENT,court_id INT,host_member_id INT,city VARCHAR(30),court_name VARCHAR(120)," +
                    "title VARCHAR(150),game_date DATE,time_slot VARCHAR(30),game_type VARCHAR(30),level VARCHAR(20)," +
                    "gender_limit VARCHAR(20),need_players INT,joined_players INT DEFAULT 0,status VARCHAR(20),note TEXT,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS game_applications(" +
                    "id INT PRIMARY KEY AUTO_INCREMENT,game_id INT,member_id INT,message VARCHAR(255),status VARCHAR(20),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS notifications(" +
                    "id INT PRIMARY KEY AUTO_INCREMENT,member_id INT,title VARCHAR(100),content VARCHAR(255),status VARCHAR(20),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS favorite_courts(id INT AUTO_INCREMENT PRIMARY KEY,member_id INT NOT NULL,court_id INT NOT NULL,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS favorite_games(id INT AUTO_INCREMENT PRIMARY KEY,member_id INT NOT NULL,game_id INT NOT NULL,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS chat_messages(id INT AUTO_INCREMENT PRIMARY KEY,game_id INT NOT NULL,member_id INT NOT NULL,message VARCHAR(500) NOT NULL,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS checkins(id INT AUTO_INCREMENT PRIMARY KEY,game_id INT NOT NULL,member_id INT NOT NULL,checkin_code VARCHAR(50),status VARCHAR(20) DEFAULT '已報到',created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            ensureDefaultMember(c, "admin", "1234", "平台管理員", "ADMIN", "臺北市", "高階", "PG 控球", 180, 76, 4.9, 72, 3200);
            ensureDefaultMember(c, "user", "1234", "測試球員", "USER", "新北市", "中階", "SG 得分", 175, 70, 4.8, 68, 2450);
            ensureDefaultCourt(c);
            checked = true;
        } catch (Exception e) {
            throw new AppException("資料庫初始化檢查失敗：" + rootMessage(e), e);
        }
    }

    private static void ensureDefaultMember(Connection c, String account, String password, String name, String role, String city, String level, String position, int height, int weight, double rating, double winRate, int xp) throws Exception {
        try (PreparedStatement q = c.prepareStatement("SELECT id FROM members WHERE account=?")) {
            q.setString(1, account);
            try (ResultSet rs = q.executeQuery()) {
                if (rs.next()) return;
            }
        }
        String sql = "INSERT INTO members(account,password,name,role,city,level,position,status,height_cm,weight_kg,hand,favorite_mode,play_style,bio,rating,win_rate,xp) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, account); ps.setString(2, password); ps.setString(3, name); ps.setString(4, role);
            ps.setString(5, city); ps.setString(6, level); ps.setString(7, position); ps.setString(8, "啟用");
            ps.setInt(9, height); ps.setInt(10, weight); ps.setString(11, "右手"); ps.setString(12, "3v3 / 5v5");
            ps.setString(13, "團隊配合"); ps.setString(14, "SportHub Taiwan 預設測試帳號。");
            ps.setDouble(15, rating); ps.setDouble(16, winRate); ps.setInt(17, xp);
            ps.executeUpdate();
        }
    }

    private static void ensureDefaultCourt(Connection c) throws Exception {
        try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM courts")) {
            if (rs.next() && rs.getInt(1) > 0) return;
        }
        try (PreparedStatement ps = c.prepareStatement("INSERT INTO courts(city,name,address,type,capacity,status,map_url) VALUES(?,?,?,?,?,?,?)")) {
            insertCourt(ps, "臺北市", "和平籃球館", "臺北市大安區敦南街", "室內", 24, "開放", "https://www.google.com/maps/search/和平籃球館");
            insertCourt(ps, "新北市", "新店陽光運動公園", "新北市新店區安業街", "戶外", 18, "開放", "https://www.google.com/maps/search/新店陽光運動公園籃球場");
            ps.executeBatch();
        }
    }

    private static void insertCourt(PreparedStatement ps, String city, String name, String address, String type, int capacity, String status, String map) throws Exception {
        ps.setString(1, city); ps.setString(2, name); ps.setString(3, address); ps.setString(4, type); ps.setInt(5, capacity); ps.setString(6, status); ps.setString(7, map); ps.addBatch();
    }

    private static boolean isUnknownDatabase(Exception e) {
        String msg = rootMessage(e).toLowerCase();
        return msg.contains("unknown database") || msg.contains("doesn't exist");
    }

    private static String parseDbName(String url) {
        String s = url.substring(url.indexOf("//") + 2);
        int slash = s.indexOf('/');
        if (slash < 0) throw new AppException("db.properties 的 url 缺少資料庫名稱，例如 jdbc:mysql://localhost:3306/basketball_v6_db");
        String db = s.substring(slash + 1);
        int q = db.indexOf('?');
        if (q >= 0) db = db.substring(0, q);
        if (!db.matches("[A-Za-z0-9_]+")) throw new AppException("資料庫名稱格式不安全：" + db);
        return db;
    }

    private static String removeDbName(String url) {
        int prefix = url.indexOf("//");
        String head = url.substring(0, prefix + 2);
        String rest = url.substring(prefix + 2);
        int slash = rest.indexOf('/');
        if (slash < 0) return url;
        String host = rest.substring(0, slash);
        String tail = rest.substring(slash + 1);
        int q = tail.indexOf('?');
        return head + host + (q >= 0 ? "/?" + tail.substring(q + 1) : "/");
    }

    private static String required(Properties p, String key) {
        String value = p.getProperty(key);
        if (value == null || value.trim().isEmpty()) throw new AppException("db.properties 缺少設定：" + key);
        return value.trim();
    }

    private static String rootMessage(Throwable e) {
        Throwable t = e;
        while (t.getCause() != null) t = t.getCause();
        return t.getMessage() == null ? t.getClass().getName() : t.getMessage();
    }
}
