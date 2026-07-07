package controller;

import javax.swing.*;
import java.awt.*;
import util.UiStyle;

public class FavoritePanel extends JPanel {
    public FavoritePanel() {
        setLayout(new BorderLayout(18, 18));
        setBackground(UiStyle.BG);
        setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));

        JPanel hero = UiStyle.hero("SAVED COURTS", "收藏球場、收藏球局、常用地點集中管理");
        add(hero, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 3, 16, 16));
        grid.setOpaque(false);
        grid.add(card("和平籃球館", "臺北市 / 室內", "4.9 ★", "今日 3 場球局", "立即查看"));
        grid.add(card("新店陽光運動公園", "新北市 / 戶外", "4.7 ★", "目前 12 人", "開啟地圖"));
        grid.add(card("臺中北區運動中心", "臺中市 / 室內", "4.8 ★", "熱門 5v5", "加入球局"));
        grid.add(card("高雄鳳山體育館", "高雄市 / 室內", "4.6 ★", "明日 2 場", "設定提醒"));
        grid.add(card("臺南公園球場", "臺南市 / 戶外", "4.5 ★", "天氣適合", "查看天氣"));
        grid.add(card("花蓮美崙球場", "花蓮縣 / 戶外", "4.8 ★", "週末熱門", "收藏中"));
        add(grid, BorderLayout.CENTER);

        JPanel bottom = UiStyle.card();
        bottom.setLayout(new BorderLayout());
        JLabel tip = new JLabel("Final v5.0：收藏中心可作為後續串接 favorite_courts / favorite_games 資料表的 UI 基礎。", SwingConstants.CENTER);
        tip.setFont(UiStyle.font(Font.BOLD, 14));
        tip.setForeground(UiStyle.MUTED);
        bottom.add(tip, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel card(String title, String meta, String rating, String status, String action) {
        JPanel p = UiStyle.card();
        p.setLayout(new BorderLayout(8, 8));
        JPanel art = new UiStyle.CourtArtPanel(meta.contains("戶外") ? "戶外" : "室內", title.hashCode());
        art.setPreferredSize(new Dimension(220, 110));
        p.add(art, BorderLayout.NORTH);
        JLabel t = new JLabel(title); t.setFont(UiStyle.font(Font.BOLD, 19)); t.setForeground(UiStyle.TEXT);
        JLabel m = new JLabel(meta + "   " + rating); m.setFont(UiStyle.body()); m.setForeground(UiStyle.MUTED);
        JLabel s = new JLabel(status); s.setFont(UiStyle.font(Font.BOLD, 14)); s.setForeground(UiStyle.ORANGE);
        JPanel mid = new JPanel(new GridLayout(3,1,2,2)); mid.setOpaque(false); mid.add(t); mid.add(m); mid.add(s);
        p.add(mid, BorderLayout.CENTER);
        p.add(UiStyle.cta(action), BorderLayout.SOUTH);
        return p;
    }
}
