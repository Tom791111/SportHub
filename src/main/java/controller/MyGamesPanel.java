package controller;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import model.GamePost;
import service.impl.GameServiceImpl;
import util.*;

public class MyGamesPanel extends JPanel {
    private JPanel listPanel;
    public MyGamesPanel() {
        setBackground(UiStyle.BG);
        setLayout(new BorderLayout(18, 18));
        setBorder(new EmptyBorder(24, 24, 24, 24));
        JPanel hero = UiStyle.hero("MY MATCHES", "我建立的・我加入的・候補紀錄・歷史球局");
        hero.setPreferredSize(new Dimension(900, 145));
        add(hero, BorderLayout.NORTH);
        listPanel = new JPanel();
        listPanel.setOpaque(false);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        JScrollPane sp = new JScrollPane(listPanel);
        sp.setBorder(null);
        sp.getViewport().setBackground(UiStyle.BG);
        add(sp, BorderLayout.CENTER);
        load();
    }
    private void load() {
        listPanel.removeAll();
        if (Session.user() == null) return;
        java.util.List<GamePost> games = new GameServiceImpl().myGames(Session.user().getId());
        if (games.isEmpty()) {
            JLabel empty = UiStyle.muted("你目前沒有建立或加入任何球局。請到『球局』頁面建立或加入。 ");
            empty.setBorder(new EmptyBorder(20, 10, 20, 10));
            listPanel.add(empty);
        }
        for (GamePost g : games) listPanel.add(card(g));
        listPanel.revalidate(); listPanel.repaint();
    }
    private JPanel card(GamePost g) {
        JPanel card = new JPanel(new BorderLayout(18, 0)) {
            protected void paintComponent(Graphics gr) {
                Graphics2D g2 = (Graphics2D) gr.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(19, 25, 34), getWidth(), getHeight(), new Color(10, 14, 21)));
                g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 24, 24);
                g2.setColor(new Color(37,99,235,90));
                g2.fillOval(getWidth()-125, -45, 150, 150);
                g2.dispose(); super.paintComponent(gr);
            }
        };
        card.setOpaque(false);
        card.setBorder(new CompoundBorder(new EmptyBorder(0,0,14,0), new EmptyBorder(18,20,18,20)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 128));
        card.setPreferredSize(new Dimension(940, 128));
        JLabel t = new JLabel(g.getTitle()); t.setFont(UiStyle.font(Font.BOLD, 20)); t.setForeground(UiStyle.TEXT);
        JLabel info = UiStyle.muted(g.getCity() + " · " + g.getCourtName() + " · " + g.getGameDate() + " " + g.getTimeSlot());
        JLabel tags = new JLabel(g.getGameType() + "   " + g.getLevel() + "   " + g.getStatus()); tags.setFont(UiStyle.font(Font.BOLD, 14)); tags.setForeground(UiStyle.AMBER);
        JPanel text = new JPanel(new GridLayout(3,1,0,4)); text.setOpaque(false); text.add(t); text.add(info); text.add(tags);
        card.add(text, BorderLayout.CENTER);
        JPanel stats = new JPanel(new GridLayout(2,1,0,4)); stats.setOpaque(false); stats.setPreferredSize(new Dimension(180,90));
        JLabel count = new JLabel(g.getJoinedPlayers()+" / "+Math.max(g.getNeedPlayers(),1), SwingConstants.RIGHT); count.setFont(new Font("Arial",Font.BOLD|Font.ITALIC,28)); count.setForeground(UiStyle.TEXT);
        JProgressBar bar = new JProgressBar(0,100); int p=Math.min(100, g.getJoinedPlayers()*100/Math.max(g.getNeedPlayers(),1)); bar.setValue(p); bar.setStringPainted(true); bar.setString(p>=100?"候補中":"已報名"); bar.setForeground(p>=100?UiStyle.ORANGE:UiStyle.GREEN); bar.setBackground(new Color(33,39,50)); bar.setBorderPainted(false);
        stats.add(count); stats.add(bar); card.add(stats, BorderLayout.EAST);
        return card;
    }
}
