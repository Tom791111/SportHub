package controller;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.*;
import model.Member;
import service.impl.*;
import util.*;

public class AdminPanel extends JPanel {
    private final DefaultTableModel mem = new DefaultTableModel(new String[]{"ID","帳號","姓名","角色","縣市","程度","位置","狀態"},0);
    private final MemberServiceImpl memberService = new MemberServiceImpl();
    private final DashboardServiceImpl dashboardService = new DashboardServiceImpl();
    private JPanel statWrap;
    private JTextArea opsText;
    private ReportChart chart;

    public AdminPanel() {
        setBackground(UiStyle.BG);
        setLayout(new BorderLayout());
        JScrollPane scroll = new JScrollPane(buildContent());
        scroll.setBorder(null);
        scroll.getViewport().setBackground(UiStyle.BG);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        add(scroll, BorderLayout.CENTER);
        load();
    }

    private JPanel buildContent() {
        JPanel root = new JPanel(null);
        root.setBackground(UiStyle.BG);
        root.setPreferredSize(new Dimension(1220, 1180));

        JPanel hero = UiStyle.hero("ADMIN COMMAND CENTER", "會員、球場、球局、通知與平台數據集中管理");
        hero.setBounds(24, 24, 1130, 170);
        root.add(hero);

        JButton refresh = UiStyle.cta("重新整理數據");
        refresh.setBounds(972, 82, 150, 42);
        hero.add(refresh);
        refresh.addActionListener(e -> load());

        statWrap = new JPanel(new GridLayout(1, 5, 14, 0));
        statWrap.setOpaque(false);
        statWrap.setBounds(24, 215, 1130, 118);
        root.add(statWrap);

        JPanel left = UiStyle.card();
        left.setLayout(null);
        left.setBounds(24, 355, 720, 350);
        root.add(left);
        JLabel lh = titleLabel("平台營運數據 Overview");
        lh.setBounds(22, 18, 350, 30);
        left.add(lh);
        chart = new ReportChart();
        chart.setBounds(20, 62, 680, 250);
        left.add(chart);
        JLabel tip = muted("以籃球平台常見營運指標呈現：會員、球場、球局、報名、通知。可作為畢業專題後台展示頁。");
        tip.setBounds(24, 318, 640, 20);
        left.add(tip);

        JPanel right = UiStyle.card();
        right.setLayout(null);
        right.setBounds(765, 355, 389, 350);
        root.add(right);
        JLabel rh = titleLabel("營運任務看板");
        rh.setBounds(22, 18, 250, 30);
        right.add(rh);
        String[] todos = {
            "今日新增球局審核",
            "熱門球場容量檢查",
            "候補名單轉正通知",
            "場地天氣風險提醒",
            "會員檢舉與評價追蹤"
        };
        int y = 64;
        for (String t : todos) {
            JPanel item = taskItem(t);
            item.setBounds(22, y, 340, 42);
            right.add(item);
            y += 50;
        }

        JPanel tablePanel = UiStyle.card();
        tablePanel.setLayout(null);
        tablePanel.setBounds(24, 730, 720, 380);
        root.add(tablePanel);
        JLabel mh = titleLabel("會員管理");
        mh.setBounds(22, 16, 250, 30);
        tablePanel.add(mh);
        JTable table = new JTable(mem);
        UiStyle.styleTable(table);
        table.setAutoCreateRowSorter(true);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 58, 680, 295);
        tablePanel.add(sp);

        JPanel ops = UiStyle.card();
        ops.setLayout(null);
        ops.setBounds(765, 730, 389, 380);
        root.add(ops);
        JLabel oh = titleLabel("v4.4 實質優化內容");
        oh.setBounds(22, 16, 280, 30);
        ops.add(oh);
        opsText = new JTextArea();
        opsText.setFont(UiStyle.body());
        opsText.setForeground(UiStyle.TEXT);
        opsText.setBackground(UiStyle.CARD_DARK);
        opsText.setEditable(false);
        opsText.setLineWrap(true);
        opsText.setWrapStyleWord(true);
        opsText.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JScrollPane osp = new JScrollPane(opsText);
        osp.setBorder(BorderFactory.createLineBorder(UiStyle.LINE));
        osp.setBounds(20, 58, 349, 295);
        ops.add(osp);
        return root;
    }

    private JLabel titleLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UiStyle.h2());
        l.setForeground(UiStyle.TEXT);
        return l;
    }
    private JLabel muted(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UiStyle.small());
        l.setForeground(UiStyle.MUTED);
        return l;
    }
    private JPanel taskItem(String text) {
        JPanel p = new JPanel(new BorderLayout(10, 0));
        p.setBackground(UiStyle.CARD_DARK);
        p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UiStyle.LINE), BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        JLabel dot = new JLabel("●");
        dot.setForeground(UiStyle.ORANGE);
        dot.setFont(new Font("Arial", Font.BOLD, 18));
        JLabel label = new JLabel(text);
        label.setForeground(UiStyle.TEXT);
        label.setFont(UiStyle.font(Font.BOLD, 13));
        p.add(dot, BorderLayout.WEST);
        p.add(label, BorderLayout.CENTER);
        return p;
    }

    void load() {
        int members = dashboardService.count("members");
        int courts = dashboardService.count("courts");
        int games = dashboardService.count("game_posts");
        int apps = dashboardService.count("game_applications");
        int notices = dashboardService.count("notifications");
        statWrap.removeAll();
        statWrap.add(UiStyle.statCard("會員總數", String.valueOf(members), "+ PLAYER"));
        statWrap.add(UiStyle.statCard("球場資料", String.valueOf(courts), "COURT"));
        statWrap.add(UiStyle.statCard("球局總數", String.valueOf(games), "MATCH"));
        statWrap.add(UiStyle.statCard("報名紀錄", String.valueOf(apps), "JOIN"));
        statWrap.add(UiStyle.statCard("通知訊息", String.valueOf(notices), "ALERT"));
        statWrap.revalidate();
        statWrap.repaint();

        int[] values = {members, courts, games, apps, notices};
        String[] labels = {"會員", "球場", "球局", "報名", "通知"};
        chart.setData(labels, values);

        mem.setRowCount(0);
        for (Member m : memberService.search("")) {
            mem.addRow(new Object[]{m.getId(), m.getAccount(), m.getName(), m.getRole(), m.getCity(), m.getLevel(), m.getPosition(), m.getStatus()});
        }
        opsText.setText("本版 v4.4 已將後台從單純表格升級成運動平台 Command Center。\n\n"+
                "新增內容：\n"+
                "1. Hero Dashboard 視覺化管理首頁。\n"+
                "2. 五大營運指標卡：會員、球場、球局、報名、通知。\n"+
                "3. 自繪長條圖報表，不需額外套件即可展示數據。\n"+
                "4. 右側營運任務看板，整理平台管理重點。\n"+
                "5. 會員管理表格保留排序與查閱功能。\n\n"+
                "熱門縣市：" + dashboardService.popularCity() + "\n"+
                "今日球局：" + dashboardService.todayGames() + "\n"+
                "候補人數：" + dashboardService.waitlistCount() + "\n\n"+
                "下一版 v4.5 建議：聊天室、通知互動、收藏與評價完整化。");
    }

    static class ReportChart extends JPanel {
        private String[] labels = {"會員","球場","球局","報名","通知"};
        private int[] values = {0,0,0,0,0};
        ReportChart() { setOpaque(false); }
        void setData(String[] labels, int[] values) { this.labels = labels; this.values = values; repaint(); }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setColor(UiStyle.CARD_DARK);
            g2.fillRoundRect(0, 0, w, h, 22, 22);
            g2.setColor(new Color(255,255,255,35));
            for (int i=0;i<5;i++) g2.drawLine(38, 30+i*38, w-20, 30+i*38);
            int max = 1;
            for (int v : values) max = Math.max(max, v);
            int barW = Math.max(50, (w-110) / values.length - 18);
            int base = h - 44;
            for (int i=0;i<values.length;i++) {
                int x = 58 + i*(barW+24);
                int bh = (int)((h-90) * (values[i] / (double)max));
                GradientPaint gp = new GradientPaint(x, base-bh, UiStyle.ORANGE, x, base, UiStyle.BLUE);
                g2.setPaint(gp);
                g2.fillRoundRect(x, base-bh, barW, bh, 14, 14);
                g2.setColor(UiStyle.TEXT);
                g2.setFont(new Font("Arial", Font.BOLD, 18));
                String val = String.valueOf(values[i]);
                g2.drawString(val, x + barW/2 - g2.getFontMetrics().stringWidth(val)/2, base-bh-8);
                g2.setColor(UiStyle.MUTED);
                g2.setFont(UiStyle.font(Font.BOLD, 13));
                g2.drawString(labels[i], x + barW/2 - g2.getFontMetrics().stringWidth(labels[i])/2, base+28);
            }
            g2.dispose();
        }
    }
}
