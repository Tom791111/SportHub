package controller;

import util.DBUtil;
import util.UiStyle;
import javax.swing.*;
import java.awt.*;
import java.io.FileInputStream;
import java.util.Properties;

public class DBConfigFrame extends JDialog {
    private final JTextField url = UiStyle.field();
    private final JTextField username = UiStyle.field();
    private final JPasswordField password = new JPasswordField();

    public DBConfigFrame(JFrame owner) {
        super(owner, "SportHub v6.0 資料庫設定", true);
        setSize(620, 430);
        setLocationRelativeTo(owner);
        setLayout(null);
        getContentPane().setBackground(UiStyle.BG);

        JLabel title = new JLabel("DATABASE SETUP");
        title.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 30));
        title.setForeground(Color.WHITE);
        title.setBounds(35, 25, 420, 40);
        add(title);

        JLabel sub = new JLabel("第一次使用或 JAR 登入失敗時，請在這裡設定 MySQL 連線。設定會存到 config/db.properties");
        sub.setFont(UiStyle.small());
        sub.setForeground(UiStyle.MUTED);
        sub.setBounds(35, 65, 540, 28);
        add(sub);

        addLabel("JDBC URL", 35, 115); url.setBounds(145, 112, 410, 34); add(url);
        addLabel("帳號", 35, 165); username.setBounds(145, 162, 410, 34); add(username);
        addLabel("密碼", 35, 215); password.setBounds(145, 212, 410, 34); stylePwd(); add(password);

        JButton test = UiStyle.ghost("測試連線"); test.setBounds(145, 285, 130, 40); add(test);
        JButton save = UiStyle.cta("儲存設定"); save.setBounds(290, 285, 130, 40); add(save);
        JButton close = UiStyle.ghost("關閉"); close.setBounds(435, 285, 120, 40); add(close);

        JLabel tip = new JLabel("預設：localhost:3306 / basketball_v6_db / root / 1234");
        tip.setFont(UiStyle.small()); tip.setForeground(UiStyle.ORANGE); tip.setBounds(145, 335, 420, 24); add(tip);

        loadCurrent();
        test.addActionListener(e -> testConnection());
        save.addActionListener(e -> saveConfig());
        close.addActionListener(e -> dispose());
    }

    private void addLabel(String s, int x, int y) { JLabel l = UiStyle.label(s); l.setBounds(x, y, 100, 28); add(l); }
    private void stylePwd(){ password.setFont(UiStyle.body()); password.setForeground(UiStyle.TEXT); password.setCaretColor(UiStyle.TEXT); password.setBackground(new Color(16,22,31)); password.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UiStyle.LINE),BorderFactory.createEmptyBorder(8,12,8,12))); }
    private void loadCurrent() {
        url.setText("jdbc:mysql://localhost:3306/basketball_v6_db?useSSL=false&serverTimezone=Asia/Taipei&allowPublicKeyRetrieval=true&characterEncoding=utf8");
        username.setText("root"); password.setText("1234");
        try {
            if (DBUtil.getExternalConfigFile().exists()) {
                Properties p = new Properties();
                try (FileInputStream in = new FileInputStream(DBUtil.getExternalConfigFile())) { p.load(in); }
                url.setText(p.getProperty("url", url.getText()));
                username.setText(p.getProperty("username", username.getText()));
                password.setText(p.getProperty("password", ""));
            }
        } catch (Exception ignored) {}
    }
    private void saveConfig() {
        try {
            DBUtil.saveExternalConfig(url.getText().trim(), username.getText().trim(), new String(password.getPassword()));
            JOptionPane.showMessageDialog(this, "已儲存到：" + DBUtil.getExternalConfigFile().getAbsolutePath());
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "儲存失敗", JOptionPane.ERROR_MESSAGE); }
    }
    private void testConnection() {
        try {
            saveConfig();
            DBUtil.getConnection().close();
            JOptionPane.showMessageDialog(this, "連線成功，資料庫與預設帳號已完成檢查。\n可使用 admin / 1234 登入。", "測試成功", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "連線失敗", JOptionPane.ERROR_MESSAGE); }
    }
}
