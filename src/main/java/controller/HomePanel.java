package controller;

import javax.swing.*;
import java.awt.*;
import service.impl.DashboardServiceImpl;
import util.*;

public class HomePanel extends JPanel {
    DashboardServiceImpl s = new DashboardServiceImpl();
    public HomePanel() {
        setLayout(new BorderLayout()); setBackground(UiStyle.BG); setBorder(BorderFactory.createEmptyBorder(24,24,24,24));
        JPanel top = new JPanel(new BorderLayout(18,18)); top.setOpaque(false); add(top, BorderLayout.NORTH);
        top.add(UiStyle.hero("LET'S PLAY BASKETBALL", "Play Together, Win Together｜找球場、揪球友、報名候補、通知管理一站完成"), BorderLayout.CENTER);
        JPanel profile = UiStyle.card(); profile.setPreferredSize(new Dimension(330, 170)); profile.setLayout(null); top.add(profile, BorderLayout.EAST);
        JLabel p = new JLabel("個人檔案"); p.setFont(UiStyle.h2()); p.setForeground(UiStyle.TEXT); p.setBounds(18,16,150,28); profile.add(p);
        JLabel name = new JLabel((Session.user()==null?"Player":Session.user().getName()) + "  Lv.12"); name.setFont(UiStyle.font(Font.BOLD,18)); name.setForeground(Color.WHITE); name.setBounds(18,58,220,28); profile.add(name);
        JLabel stats = new JLabel("球局 28　勝率 68%　評價 4.9★"); stats.setForeground(UiStyle.MUTED); stats.setFont(UiStyle.body()); stats.setBounds(18,95,280,28); profile.add(stats);
        JButton edit = UiStyle.ghost("編輯個人檔案"); edit.setBounds(18,128,250,34); profile.add(edit);

        JPanel center = new JPanel(new BorderLayout(18,18)); center.setOpaque(false); add(center, BorderLayout.CENTER);
        JPanel main = new JPanel(); main.setOpaque(false); main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS)); center.add(main, BorderLayout.CENTER);
        main.add(metricRow()); main.add(Box.createVerticalStrut(18));
        main.add(sectionTitle("🔥 今日熱門球局")); main.add(cardRow(new String[][]{{"和平籃球館","臺北市 大安區","3v3｜18:00 - 20:00","8 / 10 人","立即加入"},{"青年公園籃球場","臺北市 萬華區","5v5｜19:00 - 21:00","9 / 10 人","立即加入"},{"中正運動中心","臺北市 中正區","3v3｜20:00 - 22:00","6 / 6 人","加入候補"}}));
        main.add(Box.createVerticalStrut(18)); main.add(sectionTitle("📍 附近熱門球場"));
        main.add(cardRow(new String[][]{{"和平籃球館","室內｜4.8★","今日14人","3場球局","查看球場"},{"新生公園籃球場","戶外｜4.5★","今日9人","1場球局","查看球場"},{"中正運動中心","室內｜4.6★","今日18人","5場球局","查看球場"}}));

        JPanel right = new JPanel(); right.setOpaque(false); right.setPreferredSize(new Dimension(330,10)); right.setLayout(new GridLayout(3,1,0,18)); center.add(right, BorderLayout.EAST);
        right.add(infoCard("通知中心", "有人加入了你的球局\n球局時間已更新\n新留言：青年公園 3v3"));
        right.add(infoCard("今日天氣", "臺北市 29°C\n多雲時晴｜降雨 10%\n適合戶外打球"));
        right.add(infoCard("快速操作", "建立球局｜附近球場\n我的收藏｜邀請球友"));
    }
    private JPanel metricRow(){
        JPanel row=new JPanel(new GridLayout(1,4,16,0)); row.setOpaque(false); row.setMaximumSize(new Dimension(2000,110));
        row.add(UiStyle.metricCard("basketball","今日球局",s.todayGames()+" 場","+12%"));
        row.add(UiStyle.metricCard("people","在線球友","1,248 人","+8%"));
        row.add(UiStyle.metricCard("calendar","今日報名","326 人","+15%"));
        row.add(UiStyle.metricCard("flame","熱門球場",s.count("courts")+" 個","本週"));
        return row;
    }
    private JPanel sectionTitle(String t){ JPanel p=new JPanel(new BorderLayout()); p.setOpaque(false); p.setMaximumSize(new Dimension(2000,40)); JLabel l=new JLabel(t); l.setForeground(Color.WHITE); l.setFont(UiStyle.h2()); p.add(l,BorderLayout.WEST); return p; }
    private JPanel cardRow(String[][] data){ JPanel row=new JPanel(new GridLayout(1,data.length,16,0)); row.setOpaque(false); row.setMaximumSize(new Dimension(2000,190)); for(String[] d:data){JPanel c=UiStyle.card(); c.setLayout(null); JLabel img=new JLabel("BASKETBALL COURT",SwingConstants.CENTER); img.setOpaque(true); img.setBackground(new Color(36,44,58)); img.setForeground(new Color(255,255,255,150)); img.setFont(new Font("Arial",Font.BOLD|Font.ITALIC,16)); img.setBounds(0,0,260,58); c.add(img); JLabel title=new JLabel(d[0]); title.setForeground(Color.WHITE); title.setFont(UiStyle.h2()); title.setBounds(18,70,220,24); c.add(title); JLabel sub=new JLabel(d[1]); sub.setForeground(UiStyle.MUTED); sub.setBounds(18,98,220,22); c.add(sub); JLabel m=new JLabel(d[2]+"　"+d[3]); m.setForeground(Color.WHITE); m.setBounds(18,124,230,22); c.add(m); JButton btn=d[4].contains("候補")?UiStyle.ghost(d[4]):UiStyle.cta(d[4]); btn.setBounds(18,150,160,34); c.add(btn); row.add(c);} return row; }
    private JPanel infoCard(String title,String text){ JPanel c=UiStyle.card(); c.setLayout(new BorderLayout(0,10)); JLabel t=new JLabel(title); t.setForeground(Color.WHITE); t.setFont(UiStyle.h2()); c.add(t,BorderLayout.NORTH); JTextArea a=new JTextArea(text); a.setEditable(false); a.setOpaque(false); a.setForeground(UiStyle.MUTED); a.setFont(UiStyle.body()); c.add(a,BorderLayout.CENTER); return c; }
}
