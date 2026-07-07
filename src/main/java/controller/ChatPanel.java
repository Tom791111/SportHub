package controller;

import javax.swing.*;
import java.awt.*;
import util.UiStyle;

public class ChatPanel extends JPanel {
    private final DefaultListModel<String> messages = new DefaultListModel<>();
    public ChatPanel() {
        setLayout(new BorderLayout(18, 18));
        setBackground(UiStyle.BG);
        setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        add(UiStyle.hero("MATCH CHAT", "球局聊天室：集合提醒、臨時缺人、是否帶球、天氣與集合點溝通"), BorderLayout.NORTH);

        JPanel main = new JPanel(new BorderLayout(16, 16)); main.setOpaque(false);
        JPanel rooms = UiStyle.card(); rooms.setLayout(new GridLayout(6,1,8,8)); rooms.setPreferredSize(new Dimension(260,0));
        rooms.add(room("和平籃球館 18:00", "8/10  缺2人"));
        rooms.add(room("新店陽光 19:30", "候補 2 人"));
        rooms.add(room("臺中北區 20:00", "5v5 熱門"));
        rooms.add(room("高雄鳳山 17:00", "已成團"));
        rooms.add(room("臺南公園 16:30", "戶外 / 看天氣"));
        rooms.add(room("花蓮美崙 15:00", "週末團"));
        main.add(rooms, BorderLayout.WEST);

        JPanel chat = UiStyle.card(); chat.setLayout(new BorderLayout(12,12));
        JLabel title = new JLabel("和平籃球館 18:00｜3v3｜等級：中階"); title.setFont(UiStyle.font(Font.BOLD, 22)); title.setForeground(UiStyle.TEXT);
        chat.add(title, BorderLayout.NORTH);
        messages.addElement("阿哲：我會帶一顆室內球，大家準時到。");
        messages.addElement("Mina：我可能晚 10 分鐘，先幫我保留位置。");
        messages.addElement("小宇：今天看起來不會下雨，戶外也可以備案。");
        messages.addElement("系統：目前 8/10，還缺 2 位球友即可滿團。");
        JList<String> list = new JList<>(messages); list.setBackground(UiStyle.CARD_DARK); list.setForeground(UiStyle.TEXT); list.setFont(UiStyle.body()); list.setFixedCellHeight(42);
        chat.add(new JScrollPane(list), BorderLayout.CENTER);
        JPanel input = new JPanel(new BorderLayout(10,0)); input.setOpaque(false);
        JTextField f = UiStyle.field(); JButton send = UiStyle.cta("送出訊息");
        send.addActionListener(e -> { if(!f.getText().trim().isEmpty()){ messages.addElement("我：" + f.getText().trim()); f.setText(""); }});
        input.add(f, BorderLayout.CENTER); input.add(send, BorderLayout.EAST);
        chat.add(input, BorderLayout.SOUTH);
        main.add(chat, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
    }
    private JPanel room(String name, String sub){
        JPanel p=UiStyle.darkCard(); p.setLayout(new GridLayout(2,1));
        JLabel n=new JLabel(name); n.setFont(UiStyle.font(Font.BOLD,14)); n.setForeground(UiStyle.TEXT);
        JLabel s=new JLabel(sub); s.setFont(UiStyle.small()); s.setForeground(UiStyle.ORANGE);
        p.add(n); p.add(s); return p;
    }
}
