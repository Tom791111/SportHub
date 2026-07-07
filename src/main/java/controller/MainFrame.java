package controller;

import javax.swing.*;
import java.awt.*;
import util.*;

public class MainFrame extends JFrame {
    private final JPanel content = new JPanel(new CardLayout());
    private final String[] names = {"首頁儀表板","球場探索","建立/加入球局","我的球局","收藏中心","球局聊天室","通知中心","個人檔案","管理後台","平台營運架構"};
    private final String[] keys = {"home","courts","games","mine","favorites","chat","notice","profile","admin","ops"};

    public MainFrame() {
        setTitle("SportHub Taiwan Final v5.0 Enterprise Edition");
        setSize(1500, 940);
        setMinimumSize(new Dimension(1280, 820));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UiStyle.BG);
        add(buildSidebar(), BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        content.add(new HomePanel(), "home");
        content.add(new CourtPanel(), "courts");
        content.add(new GamePanel(), "games");
        content.add(new MyGamesPanel(), "mine");
        content.add(new FavoritePanel(), "favorites");
        content.add(new ChatPanel(), "chat");
        content.add(new NotificationPanel(), "notice");
        content.add(new ProfilePanel(), "profile");
        content.add(new AdminPanel(), "admin");
        content.add(new OpsPanel(), "ops");
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel(null);
        side.setPreferredSize(new Dimension(230, 0));
        side.setBackground(UiStyle.NAVY);
        JLabel logo = new JLabel("SPORT<span style='color:#ff6b00'>HUB</span>");
        logo.setText("<html><b>SPORT</b><b style='color:#ff6b00'>HUB</b><br><span style='font-size:10px'>TAIWAN BASKETBALL</span></html>");
        logo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 24));
        logo.setForeground(Color.WHITE);
        logo.setBounds(24, 22, 180, 58);
        side.add(logo);
        int y = 105;
        String[] icons = {"HOME", "COURT", "GAME", "MY", "SAVE", "CHAT", "BELL", "PRO", "ADMIN", "OPS"};
        for (int i = 0; i < names.length; i++) {
            JButton b = navButton(icons[i] + "   " + names[i]);
            final String key = keys[i];
            b.setBounds(14, y, 202, 40);
            b.addActionListener(e -> ((CardLayout) content.getLayout()).show(content, key));
            side.add(b); y += 46;
        }
        JLabel slogan = new JLabel("<html><b>PLAY HARD</b><br><span style='color:#ff6b00'>PLAY SMART</span></html>");
        slogan.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));
        slogan.setForeground(Color.WHITE);
        slogan.setBounds(24, 790, 170, 70);
        side.add(slogan);
        return side;
    }

    private JButton navButton(String text) {
        JButton b = new JButton(text);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(UiStyle.font(Font.BOLD, 14));
        b.setForeground(new Color(218, 224, 234));
        b.setBackground(UiStyle.NAVY);
        b.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 8));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }
}
