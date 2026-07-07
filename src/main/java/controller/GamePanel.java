package controller;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.*;
import model.*;
import service.impl.*;
import util.*;

public class GamePanel extends JPanel {
    private final GameServiceImpl svc = new GameServiceImpl();
    private final CourtServiceImpl courtSvc = new CourtServiceImpl();
    private final java.util.List<GamePost> cache = new ArrayList<>();

    private JPanel listPanel;
    private JTextField kw = UiStyle.field();
    private JTextField id = UiStyle.field();
    private JTextField courtId = UiStyle.field();
    private JTextField courtName = UiStyle.field();
    private JTextField title = UiStyle.field();
    private JTextField date = UiStyle.field();
    private JTextField need = UiStyle.field();
    private JTextArea note = new JTextArea();

    private JComboBox<String> city = new JComboBox<>(UiStyle.CITIES);
    private JComboBox<String> type = new JComboBox<>(new String[]{"全部", "室內", "戶外"});
    private JComboBox<String> level = new JComboBox<>(new String[]{"全部", "新手", "初階", "中階", "高階"});
    private JComboBox<String> gameType = new JComboBox<>(new String[]{"3v3", "5v5", "鬥牛", "投籃練習"});
    private JComboBox<String> time = new JComboBox<>(new String[]{"08:00-10:00", "10:00-12:00", "14:00-16:00", "16:00-18:00", "18:00-20:00", "20:00-22:00"});
    private JComboBox<String> fLevel = new JComboBox<>(new String[]{"新手", "初階", "中階", "高階"});
    private JComboBox<String> gender = new JComboBox<>(new String[]{"不限", "男生", "女生"});
    private JComboBox<String> status = new JComboBox<>(new String[]{"徵人中", "已滿", "取消"});

    public GamePanel() {
        setBackground(UiStyle.BG);
        setLayout(new BorderLayout(18, 18));
        setBorder(new EmptyBorder(22, 24, 22, 24));

        add(buildTop(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        date.setText(java.time.LocalDate.now().toString());
        id.setEditable(false);
        load();
    }

    private JPanel buildTop() {
        JPanel wrap = new JPanel(new BorderLayout(16, 12));
        wrap.setOpaque(false);

        JPanel hero = UiStyle.hero("MATCH HUB", "建立球局・線上加入・額滿候補・快速揪團");
        hero.setPreferredSize(new Dimension(900, 145));
        wrap.add(hero, BorderLayout.NORTH);

        JPanel filters = UiStyle.card();
        filters.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 8));
        kw.setPreferredSize(new Dimension(190, 34));
        styleCombos(city, type, level);
        city.setPreferredSize(new Dimension(135, 34));
        type.setPreferredSize(new Dimension(95, 34));
        level.setPreferredSize(new Dimension(95, 34));
        JButton search = UiStyle.cta("搜尋球局");
        JButton all = UiStyle.ghost("重置");
        JButton quick = UiStyle.primary("快速建立今天球局");
        filters.add(UiStyle.muted("關鍵字")); filters.add(kw);
        filters.add(UiStyle.muted("縣市")); filters.add(city);
        filters.add(UiStyle.muted("場地")); filters.add(type);
        filters.add(UiStyle.muted("程度")); filters.add(level);
        filters.add(search); filters.add(all); filters.add(quick);
        search.addActionListener(e -> load());
        all.addActionListener(e -> { kw.setText(""); city.setSelectedItem("全部"); type.setSelectedItem("全部"); level.setSelectedItem("全部"); load(); });
        quick.addActionListener(e -> { clearForm(); title.setText("今晚臨打團"); need.setText("10"); note.setText("歡迎準時到場，請自備水與球鞋。"); });
        wrap.add(filters, BorderLayout.CENTER);
        return wrap;
    }

    private JPanel buildCenter() {
        JPanel center = new JPanel(new BorderLayout(18, 0));
        center.setOpaque(false);
        listPanel = new JPanel();
        listPanel.setOpaque(false);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        JScrollPane sc = new JScrollPane(listPanel);
        sc.setBorder(null);
        sc.getViewport().setBackground(UiStyle.BG);
        sc.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        center.add(sc, BorderLayout.CENTER);
        center.add(buildForm(), BorderLayout.EAST);
        return center;
    }

    private JPanel buildForm() {
        JPanel outer = UiStyle.card(new Color(12, 16, 24));
        outer.setPreferredSize(new Dimension(360, 610));
        outer.setLayout(new BorderLayout(0, 12));

        JLabel head = new JLabel("CREATE MATCH");
        head.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 24));
        head.setForeground(UiStyle.TEXT);
        outer.add(head, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 0, 8, 0); g.fill = GridBagConstraints.HORIZONTAL; g.gridx = 0; g.weightx = 1;

        styleCombos(gameType, time, fLevel, gender, status);
        note.setFont(UiStyle.body()); note.setForeground(UiStyle.TEXT); note.setCaretColor(UiStyle.TEXT); note.setBackground(new Color(13,18,27)); note.setLineWrap(true); note.setWrapStyleWord(true); note.setBorder(new EmptyBorder(9, 12, 9, 12));

        addField(form, g, "ID", id);
        addField(form, g, "球場ID", courtId);
        addField(form, g, "球場名稱", courtName);
        addField(form, g, "球局標題", title);
        addField(form, g, "日期 yyyy-MM-dd", date);
        addCombo(form, g, "時段", time);
        addCombo(form, g, "賽制", gameType);
        addCombo(form, g, "程度", fLevel);
        addCombo(form, g, "性別限制", gender);
        addField(form, g, "人數上限", need);
        addCombo(form, g, "狀態", status);
        addArea(form, g, "球局說明", note);

        JScrollPane fsp = new JScrollPane(form);
        fsp.setBorder(null); fsp.getViewport().setBackground(new Color(12,16,24));
        outer.add(fsp, BorderLayout.CENTER);

        JPanel actions = new JPanel(new GridLayout(2, 2, 10, 10));
        actions.setOpaque(false);
        JButton save = UiStyle.cta("儲存球局");
        JButton join = UiStyle.primary("加入/候補");
        JButton list = UiStyle.ghost("名單");
        JButton clear = UiStyle.ghost("清空");
        actions.add(save); actions.add(join); actions.add(list); actions.add(clear);
        outer.add(actions, BorderLayout.SOUTH);
        save.addActionListener(e -> save());
        join.addActionListener(e -> join());
        list.addActionListener(e -> showApps());
        clear.addActionListener(e -> clearForm());
        return outer;
    }

    private void addField(JPanel p, GridBagConstraints g, String label, JTextField f) { p.add(UiStyle.muted(label), g); g.gridy++; f.setPreferredSize(new Dimension(300, 34)); p.add(f, g); g.gridy++; }
    private void addCombo(JPanel p, GridBagConstraints g, String label, JComboBox<String> c) { p.add(UiStyle.muted(label), g); g.gridy++; c.setPreferredSize(new Dimension(300, 34)); p.add(c, g); g.gridy++; }
    private void addArea(JPanel p, GridBagConstraints g, String label, JTextArea a) { p.add(UiStyle.muted(label), g); g.gridy++; JScrollPane sp = new JScrollPane(a); sp.setPreferredSize(new Dimension(300, 78)); sp.setBorder(new LineBorder(UiStyle.LINE)); p.add(sp, g); g.gridy++; }
    private void styleCombos(JComboBox<?>... cs) { for (JComboBox<?> c : cs) UiStyle.styleCombo(c); }

    private void load() {
        cache.clear();
        cache.addAll(svc.search(String.valueOf(city.getSelectedItem()), String.valueOf(type.getSelectedItem()), String.valueOf(level.getSelectedItem()), kw.getText()));
        listPanel.removeAll();
        if (cache.isEmpty()) {
            JLabel empty = UiStyle.muted("目前沒有符合條件的球局，可以右側建立一場新的球局。");
            empty.setBorder(new EmptyBorder(20, 10, 20, 10));
            listPanel.add(empty);
        } else {
            for (GamePost gp : cache) listPanel.add(gameCard(gp));
        }
        listPanel.revalidate(); listPanel.repaint();
    }

    private JPanel gameCard(GamePost gp) {
        JPanel card = new JPanel(new BorderLayout(16, 0)) {
            protected void paintComponent(Graphics gr) {
                Graphics2D g2 = (Graphics2D) gr.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(18, 24, 35), getWidth(), getHeight(), new Color(12, 15, 22)));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                g2.setColor(new Color(255, 106, 0, 110));
                g2.fillRoundRect(0, 0, 7, getHeight(), 18, 18);
                UiStyle.drawBasketball(g2, getWidth() - 92, 18, 58, new Color(255, 106, 0, 55));
                g2.dispose(); super.paintComponent(gr);
            }
        };
        card.setOpaque(false);
        card.setBorder(new CompoundBorder(new EmptyBorder(0, 0, 14, 0), new EmptyBorder(16, 18, 16, 18)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 146));
        card.setPreferredSize(new Dimension(760, 146));

        JPanel left = new JPanel(new GridLayout(4, 1, 0, 4)); left.setOpaque(false);
        JLabel titleLb = new JLabel(gp.getTitle()); titleLb.setFont(UiStyle.font(Font.BOLD, 20)); titleLb.setForeground(UiStyle.TEXT);
        JLabel info = UiStyle.muted(gp.getCity() + " · " + gp.getCourtName() + " · " + gp.getGameDate() + " " + gp.getTimeSlot());
        JLabel rule = new JLabel(gp.getGameType() + " / " + gp.getLevel() + " / " + gp.getGenderLimit()); rule.setFont(UiStyle.font(Font.BOLD, 14)); rule.setForeground(UiStyle.AMBER);
        JLabel noteLb = UiStyle.muted(gp.getNote() == null || gp.getNote().isEmpty() ? "主揪尚未填寫說明" : gp.getNote());
        left.add(titleLb); left.add(info); left.add(rule); left.add(noteLb);
        card.add(left, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout(0, 8)); right.setOpaque(false); right.setPreferredSize(new Dimension(210, 100));
        int joined = gp.getJoinedPlayers(); int cap = Math.max(gp.getNeedPlayers(), 1); int percent = Math.min(100, joined * 100 / cap);
        JLabel count = new JLabel(joined + " / " + cap, SwingConstants.RIGHT); count.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 28)); count.setForeground(percent >= 100 ? UiStyle.ORANGE : UiStyle.TEXT);
        JProgressBar bar = new JProgressBar(0, 100); bar.setValue(percent); bar.setStringPainted(true); bar.setString(percent >= 100 ? "候補開放" : "尚可加入"); bar.setForeground(percent >= 100 ? UiStyle.ORANGE : UiStyle.GREEN); bar.setBackground(new Color(33, 39, 50)); bar.setBorderPainted(false);
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0)); buttons.setOpaque(false);
        JButton pick = UiStyle.ghost("選取"); JButton join = percent >= 100 ? UiStyle.outlineOrange("候補") : UiStyle.cta("加入");
        buttons.add(pick); buttons.add(join);
        right.add(count, BorderLayout.NORTH); right.add(bar, BorderLayout.CENTER); right.add(buttons, BorderLayout.SOUTH);
        card.add(right, BorderLayout.EAST);
        pick.addActionListener(e -> pick(gp));
        join.addActionListener(e -> { pick(gp); join(); });
        return card;
    }

    private void pick(GamePost gp) {
        id.setText("" + gp.getId()); courtId.setText("" + gp.getCourtId()); courtName.setText(gp.getCourtName()); title.setText(gp.getTitle());
        date.setText(gp.getGameDate()); time.setSelectedItem(gp.getTimeSlot()); gameType.setSelectedItem(gp.getGameType()); fLevel.setSelectedItem(gp.getLevel());
        gender.setSelectedItem(gp.getGenderLimit()); need.setText("" + gp.getNeedPlayers()); status.setSelectedItem(gp.getStatus()); note.setText(gp.getNote());
    }

    private void clearForm() { id.setText(""); courtId.setText(""); courtName.setText(""); title.setText(""); date.setText(java.time.LocalDate.now().toString()); need.setText(""); note.setText(""); status.setSelectedItem("徵人中"); }

    private GamePost form() {
        GamePost gp = new GamePost();
        gp.setId(id.getText().isEmpty() ? 0 : Integer.parseInt(id.getText()));
        gp.setCourtId(Integer.parseInt(courtId.getText().isEmpty() ? "0" : courtId.getText()));
        Court c = courtSvc.find(gp.getCourtId());
        gp.setHostMemberId(Session.user().getId());
        gp.setCity(c == null ? String.valueOf(city.getSelectedItem()) : c.getCity());
        gp.setCourtName(courtName.getText().isEmpty() && c != null ? c.getName() : courtName.getText());
        gp.setTitle(title.getText()); gp.setGameDate(date.getText()); gp.setTimeSlot(String.valueOf(time.getSelectedItem()));
        gp.setGameType(String.valueOf(gameType.getSelectedItem())); gp.setLevel(String.valueOf(fLevel.getSelectedItem())); gp.setGenderLimit(String.valueOf(gender.getSelectedItem()));
        gp.setNeedPlayers(Integer.parseInt(need.getText().isEmpty() ? "0" : need.getText())); gp.setJoinedPlayers(0); gp.setStatus(String.valueOf(status.getSelectedItem())); gp.setNote(note.getText());
        return gp;
    }

    private void save() { try { GamePost gp = form(); if (gp.getId() == 0) svc.save(gp); else svc.update(gp); load(); JOptionPane.showMessageDialog(this, "球局已儲存"); } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); } }
    private void join() { try { if (id.getText().isEmpty()) return; String msg = JOptionPane.showInputDialog(this, "留言給主揪", ""); svc.join(Integer.parseInt(id.getText()), Session.user().getId(), msg == null ? "" : msg); load(); JOptionPane.showMessageDialog(this, "報名完成，額滿時會自動列入候補"); } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); } }
    private void showApps() { try { if (id.getText().isEmpty()) return; StringBuilder sb = new StringBuilder(); for (GameApplication a : svc.applications(Integer.parseInt(id.getText()))) sb.append(a.getMemberName()).append(" - ").append(a.getStatus()).append(" - ").append(a.getMessage()).append("\n"); JOptionPane.showMessageDialog(this, sb.length() == 0 ? "尚無報名名單" : sb.toString()); } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); } }
}
