package controller;

import javax.swing.*;import java.awt.*;import model.Member;import service.impl.MemberServiceImpl;import util.*;

public class ProfilePanel extends JPanel{
    JTextField id=UiStyle.field(), acc=UiStyle.field(), pwd=UiStyle.field(), name=UiStyle.field(), height=UiStyle.field(), weight=UiStyle.field();
    JTextArea bio=new JTextArea();
    JComboBox<String> city=new JComboBox<>(UiStyle.CITIES), level=new JComboBox<>(new String[]{"新手","初階","中階","高階","職業級"}), pos=new JComboBox<>(new String[]{"PG 控球","SG 得分","SF 小前鋒","PF 大前鋒","C 中鋒","不限"}), hand=new JComboBox<>(new String[]{"右手","左手","雙手"}), mode=new JComboBox<>(new String[]{"3v3","5v5","3v3 / 5v5","鬥牛","訓練賽"}), style=new JComboBox<>(new String[]{"速度切入","外線射手","防守型","籃板苦工","組織控場","團隊配合"});
    JLabel playerName=new JLabel("PLAYER"), levelText=new JLabel("LV.12"), statGames=new JLabel("28"), statWin=new JLabel("68%"), statRating=new JLabel("4.9 ★"), xpText=new JLabel("2,450 / 3,600 XP");
    JProgressBar xp=new JProgressBar(0,3600);
    public ProfilePanel(){setBackground(UiStyle.BG);setLayout(new BorderLayout(22,22));setBorder(BorderFactory.createEmptyBorder(24,24,24,24));add(hero(),BorderLayout.NORTH);JPanel center=new JPanel(new GridLayout(1,2,22,0));center.setOpaque(false);center.add(formCard());center.add(summaryCard());add(center,BorderLayout.CENTER);load();}
    JPanel hero(){JPanel h=UiStyle.hero("PLAYER PROFILE","建立你的籃球身份：位置、程度、出沒地區與球風，讓系統推薦更適合的球局。");h.setPreferredSize(new Dimension(100,140));return h;}
    JPanel formCard(){
        JPanel p=UiStyle.card();
        p.setLayout(null);
        JLabel t=title("個人資料設定");
        t.setBounds(24,18,300,30);
        p.add(t);

        JLabel hint=UiStyle.muted("基本帳號與球員能力分欄顯示，避免欄位被壓縮。");
        hint.setBounds(24,48,620,24);
        p.add(hint);

        int leftX=24, rightX=400, y=84, gap=52;
        row(p,"會員ID",id,leftX,y); id.setEditable(false);
        row(p,"帳號",acc,rightX,y); y+=gap;
        row(p,"密碼",pwd,leftX,y);
        row(p,"暱稱",name,rightX,y); y+=gap;
        combo(p,"出沒縣市",city,leftX,y);
        combo(p,"程度",level,rightX,y); y+=gap;
        combo(p,"位置",pos,leftX,y);
        combo(p,"慣用手",hand,rightX,y); y+=gap;
        combo(p,"偏好賽制",mode,leftX,y);
        combo(p,"球風",style,rightX,y); y+=gap;
        row(p,"身高 cm",height,leftX,y);
        row(p,"體重 kg",weight,rightX,y); y+=gap;

        JLabel lb=UiStyle.label("自我介紹");
        lb.setBounds(24,y,110,28);
        p.add(lb);
        bio.setLineWrap(true);
        bio.setWrapStyleWord(true);
        bio.setFont(UiStyle.body());
        bio.setForeground(UiStyle.TEXT);
        bio.setCaretColor(UiStyle.TEXT);
        bio.setBackground(new Color(16,22,31));
        bio.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UiStyle.LINE),BorderFactory.createEmptyBorder(8,10,8,10)));
        JScrollPane sp=new JScrollPane(bio);
        sp.setBounds(124,y,620,92);
        p.add(sp);

        JButton save=UiStyle.cta("儲存球員檔案");
        save.setBounds(124,y+112,200,42);
        p.add(save);
        JButton reload=UiStyle.ghost("重新載入");
        reload.setBounds(340,y+112,180,42);
        p.add(reload);
        save.addActionListener(e->save());
        reload.addActionListener(e->load());
        return p;
    }
    JPanel summaryCard(){JPanel p=UiStyle.card();p.setLayout(null);JLabel t=title("球員名片預覽");t.setBounds(24,20,300,34);p.add(t);JPanel avatar=new AvatarPanel();avatar.setBounds(34,78,130,130);p.add(avatar);playerName.setFont(UiStyle.font(Font.BOLD,28));playerName.setForeground(Color.WHITE);playerName.setBounds(190,85,330,40);p.add(playerName);levelText.setFont(UiStyle.font(Font.BOLD,16));levelText.setForeground(UiStyle.ORANGE);levelText.setBounds(192,128,180,28);p.add(levelText);xpText.setFont(UiStyle.small());xpText.setForeground(UiStyle.MUTED);xpText.setBounds(192,164,180,24);p.add(xpText);xp.setBounds(192,195,280,12);xp.setValue(2450);xp.setForeground(UiStyle.ORANGE);xp.setBackground(UiStyle.LINE);xp.setBorderPainted(false);p.add(xp);
        addStat(p,"球局數",statGames,45,255);addStat(p,"勝率",statWin,210,255);addStat(p,"評價",statRating,375,255);
        JTextArea tips=new JTextArea("下一階段 v4.2 會接續優化：\n\n1. 球場探索卡片加入真實背景圖欄位\n2. 地圖與天氣整合到球場詳細頁\n3. 建立球局時依個人程度自動推薦場地\n4. 個人檔案可影響 AI 推薦球局與球友配對\n\n目前 v4.1 已將會員中心從 CRUD 表單升級成運動平台球員檔案。 ");tips.setFont(UiStyle.body());tips.setForeground(UiStyle.MUTED);tips.setBackground(UiStyle.CARD);tips.setEditable(false);tips.setLineWrap(true);tips.setWrapStyleWord(true);JScrollPane sp=new JScrollPane(tips);sp.setBounds(34,365,520,245);p.add(sp);return p;}
    void addStat(JPanel p,String label,JLabel value,int x,int y){JLabel l=UiStyle.muted(label);l.setHorizontalAlignment(SwingConstants.CENTER);l.setBounds(x,y,125,24);p.add(l);value.setFont(UiStyle.number());value.setForeground(Color.WHITE);value.setHorizontalAlignment(SwingConstants.CENTER);value.setBounds(x,y+28,125,45);p.add(value);}
    JLabel title(String s){JLabel l=new JLabel(s);l.setFont(UiStyle.h2());l.setForeground(UiStyle.ORANGE);return l;}
    void row(JPanel p,String lab,JTextField f,int x,int y){JLabel l=UiStyle.label(lab);l.setBounds(x,y,96,30);p.add(l);f.setBounds(x+100,y,245,36);p.add(f);}void combo(JPanel p,String lab,JComboBox<?> box,int x,int y){JLabel l=UiStyle.label(lab);l.setBounds(x,y,96,30);p.add(l);UiStyle.styleCombo(box);box.setBounds(x+100,y,245,36);p.add(box);}int toInt(String s){try{return Integer.parseInt(s.trim());}catch(Exception e){return 0;}}
    void load(){Member m=Session.user();if(m==null)return;Member fresh=new MemberServiceImpl().find(m.getId());if(fresh!=null){Session.login(fresh);m=fresh;}id.setText(""+m.getId());acc.setText(n(m.getAccount()));pwd.setText(n(m.getPassword()));name.setText(n(m.getName()));city.setSelectedItem(n(m.getCity()));level.setSelectedItem(n(m.getLevel()));pos.setSelectedItem(n(m.getPosition()));hand.setSelectedItem(n(m.getHand()));mode.setSelectedItem(n(m.getFavoriteMode()));style.setSelectedItem(n(m.getPlayStyle()));height.setText(m.getHeightCm()==0?"":String.valueOf(m.getHeightCm()));weight.setText(m.getWeightKg()==0?"":String.valueOf(m.getWeightKg()));bio.setText(n(m.getBio()));playerName.setText(n(m.getName()));levelText.setText("LV."+(m.getXp()/300+1)+"  "+n(m.getLevel())+" / "+n(m.getPosition()));xp.setValue(Math.min(3600,Math.max(0,m.getXp())));xpText.setText(m.getXp()+" / 3,600 XP");statRating.setText(String.format("%.1f ★",m.getRating()==0?4.8:m.getRating()));statWin.setText(String.format("%.0f%%",m.getWinRate()==0?68:m.getWinRate()));}
    String n(String s){return s==null?"":s;}
    void save(){try{Member m=Session.user();m.setAccount(acc.getText());m.setPassword(pwd.getText());m.setName(name.getText());m.setCity(String.valueOf(city.getSelectedItem()));m.setLevel(String.valueOf(level.getSelectedItem()));m.setPosition(String.valueOf(pos.getSelectedItem()));m.setHand(String.valueOf(hand.getSelectedItem()));m.setFavoriteMode(String.valueOf(mode.getSelectedItem()));m.setPlayStyle(String.valueOf(style.getSelectedItem()));m.setHeightCm(toInt(height.getText()));m.setWeightKg(toInt(weight.getText()));m.setBio(bio.getText());if(m.getRating()==0)m.setRating(4.8);if(m.getWinRate()==0)m.setWinRate(68);if(m.getXp()==0)m.setXp(2450);new MemberServiceImpl().update(m);Session.login(new MemberServiceImpl().find(m.getId()));load();JOptionPane.showMessageDialog(this,"個人檔案已更新，球員名片同步刷新");}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}}
    static class AvatarPanel extends JPanel{AvatarPanel(){setOpaque(false);}protected void paintComponent(Graphics g){Graphics2D g2=(Graphics2D)g;g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);int w=getWidth(),h=getHeight();g2.setColor(UiStyle.ORANGE);g2.fillOval(0,0,w,h);g2.setColor(new Color(18,24,34));g2.fillOval(8,8,w-16,h-16);g2.setColor(UiStyle.ORANGE);g2.setStroke(new BasicStroke(5f));g2.drawOval(30,30,w-60,h-60);g2.drawLine(w/2,32,w/2,h-32);g2.drawArc(18,42,64,72,270,180);g2.drawArc(w-82,42,64,72,90,180);g2.drawLine(34,h/2,w-34,h/2);}}
}
