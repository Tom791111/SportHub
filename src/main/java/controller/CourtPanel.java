package controller;

import javax.swing.*;
import java.awt.*;
import model.Court;
import service.impl.CourtServiceImpl;
import util.*;

public class CourtPanel extends JPanel {
    private final CourtServiceImpl svc = new CourtServiceImpl();
    private final JPanel list = new JPanel();
    private final JTextField kw = UiStyle.field();
    private final JTextField id = UiStyle.field(), name = UiStyle.field(), addr = UiStyle.field(), cap = UiStyle.field(), map = UiStyle.field();
    private final JComboBox<String> city = new JComboBox<>(UiStyle.CITIES), type = new JComboBox<>(new String[]{"全部","室內","戶外"}), status = new JComboBox<>(new String[]{"全部","開放","維護","關閉"});
    private final JComboBox<String> fCity = new JComboBox<>(UiStyle.CITIES), fType = new JComboBox<>(new String[]{"室內","戶外"}), fStatus = new JComboBox<>(new String[]{"開放","維護","關閉"});
    private final JLabel selectedTitle = new JLabel("尚未選取球場");
    private final JLabel selectedMeta = new JLabel("請從左側球場卡片選擇場地");
    private final JPanel preview = new UiStyle.CourtArtPanel("室內", 1);

    public CourtPanel(){
        setLayout(new BorderLayout(18,18)); setBackground(UiStyle.BG); setBorder(BorderFactory.createEmptyBorder(24,24,24,24));
        add(UiStyle.hero("COURT EXPLORER", "球場探索 / 場地管理｜Card Grid、籃球視覺背景、地圖與天氣快速操作"), BorderLayout.NORTH);
        JPanel body=new JPanel(new BorderLayout(22,0)); body.setOpaque(false); add(body,BorderLayout.CENTER);
        JPanel center=new JPanel(new BorderLayout(0,16)); center.setOpaque(false); body.add(center,BorderLayout.CENTER);
        center.add(topArea(),BorderLayout.NORTH);
        list.setOpaque(false); list.setLayout(new GridLayout(0,3,18,18));
        JScrollPane sp=new JScrollPane(list); sp.setBorder(null); sp.getViewport().setBackground(UiStyle.BG); sp.getVerticalScrollBar().setUnitIncrement(18); center.add(sp,BorderLayout.CENTER);
        JPanel form=form(); form.setPreferredSize(new Dimension(420,10)); form.setMinimumSize(new Dimension(420,10)); body.add(form,BorderLayout.EAST);
        load();
    }
    private JPanel topArea(){
        JPanel box=new JPanel(new BorderLayout(0,14)); box.setOpaque(false);
        JPanel stats=new JPanel(new GridLayout(1,4,14,0)); stats.setOpaque(false);
        stats.add(UiStyle.statCard("熱門球場","12","+ 本週"));
        stats.add(UiStyle.statCard("室內場地","36","穩定開放"));
        stats.add(UiStyle.statCard("戶外場地","28","看天氣"));
        stats.add(UiStyle.statCard("即時球局","18","等待加入"));
        box.add(stats,BorderLayout.NORTH);
        box.add(filter(),BorderLayout.CENTER);
        return box;
    }
    private JPanel filter(){
        JPanel p=UiStyle.card(); p.setLayout(new GridBagLayout()); UiStyle.styleCombo(city);UiStyle.styleCombo(type);UiStyle.styleCombo(status);
        kw.setToolTipText("可搜尋球場名稱或地址，例如：和平、青年、公園");
        JButton search=UiStyle.cta("查詢球場"); JButton all=UiStyle.ghost("全部資料");
        GridBagConstraints g=new GridBagConstraints(); g.insets=new Insets(4,6,4,6); g.fill=GridBagConstraints.HORIZONTAL; g.gridy=0;
        g.gridx=0; g.weightx=2.2; p.add(kw,g); g.gridx=1;g.weightx=1;p.add(city,g); g.gridx=2;p.add(type,g); g.gridx=3;p.add(status,g); g.gridx=4;g.weightx=0;p.add(search,g); g.gridx=5;p.add(all,g);
        search.addActionListener(e->load()); all.addActionListener(e->{kw.setText("");city.setSelectedItem("全部");type.setSelectedItem("全部");status.setSelectedItem("全部");load();}); return p;
    }
    private JPanel form(){
        JPanel p=UiStyle.card(); p.setLayout(new BorderLayout(0,14));
        JPanel top=new JPanel(new BorderLayout(0,10)); top.setOpaque(false);
        selectedTitle.setForeground(Color.WHITE); selectedTitle.setFont(UiStyle.h2());
        selectedMeta.setForeground(UiStyle.MUTED); selectedMeta.setFont(UiStyle.small());
        preview.setPreferredSize(new Dimension(360,112));
        top.add(preview,BorderLayout.NORTH);
        JPanel head=new JPanel(new GridLayout(0,1,0,2)); head.setOpaque(false); head.add(titleLabel("球場詳細資訊")); head.add(selectedTitle); head.add(selectedMeta); top.add(head,BorderLayout.CENTER);
        p.add(top,BorderLayout.NORTH);
        JPanel f=new JPanel(new GridBagLayout()); f.setOpaque(false); p.add(f,BorderLayout.CENTER); id.setEditable(false); UiStyle.styleCombo(fCity);UiStyle.styleCombo(fType);UiStyle.styleCombo(fStatus);
        addField(f,0,"ID",id); addField(f,1,"縣市",fCity); addField(f,2,"球場名稱",name); addField(f,3,"地址",addr); addField(f,4,"類型",fType); addField(f,5,"容量",cap); addField(f,6,"狀態",fStatus); addField(f,7,"地圖URL",map);
        JPanel a=new JPanel(new GridLayout(3,2,10,10)); a.setOpaque(false); JButton save=UiStyle.cta("新增 / 修改"), del=UiStyle.ghost("刪除"), open=UiStyle.primary("開啟地圖"), weather=UiStyle.outlineOrange("查看天氣"), clear=UiStyle.ghost("清空"), refresh=UiStyle.primary("刷新");
        a.add(save);a.add(del);a.add(open);a.add(weather);a.add(clear);a.add(refresh); p.add(a,BorderLayout.SOUTH);
        save.addActionListener(e->save()); del.addActionListener(e->delete()); open.addActionListener(e->BrowserUtil.open(map.getText().isEmpty()?"https://www.google.com/maps/search/"+addr.getText():map.getText())); weather.addActionListener(e->BrowserUtil.open("https://www.google.com/search?q="+fCity.getSelectedItem()+"+籃球場+天氣")); clear.addActionListener(e->clearForm()); refresh.addActionListener(e->load()); return p;
    }
    private JLabel titleLabel(String s){ JLabel l=new JLabel(s); l.setForeground(UiStyle.ORANGE); l.setFont(UiStyle.font(Font.BOLD,20)); return l; }
    private void addField(JPanel p,int row,String label,JComponent c){
        GridBagConstraints g=new GridBagConstraints();
        g.gridx=0; g.gridy=row; g.insets=new Insets(6,0,6,12); g.anchor=GridBagConstraints.WEST; g.weightx=0;
        JLabel l=UiStyle.label(label); l.setPreferredSize(new Dimension(78,30)); p.add(l,g);
        g.gridx=1; g.fill=GridBagConstraints.HORIZONTAL; g.weightx=1.0;
        c.setPreferredSize(new Dimension(260,36)); c.setMinimumSize(new Dimension(220,36));
        p.add(c,g);
    }
    private void load(){ list.removeAll(); java.util.List<Court> data=svc.search(kw.getText(),String.valueOf(city.getSelectedItem()),String.valueOf(type.getSelectedItem()),String.valueOf(status.getSelectedItem())); if(data.isEmpty()){ JLabel empty=new JLabel("目前沒有符合條件的球場，請調整搜尋條件",SwingConstants.CENTER); empty.setForeground(UiStyle.MUTED); empty.setFont(UiStyle.h2()); JPanel p=UiStyle.card(); p.setLayout(new BorderLayout()); p.add(empty,BorderLayout.CENTER); list.add(p); } else { for(Court c:data){ list.add(courtCard(c)); } } list.revalidate(); list.repaint(); }
    private JPanel courtCard(Court c){
        JPanel p=UiStyle.card(); p.setLayout(new BorderLayout(0,10)); p.setPreferredSize(new Dimension(280,265));
        JPanel art=new UiStyle.CourtArtPanel(c.getType(), c.getId()); art.setPreferredSize(new Dimension(280,86)); art.setLayout(null);
        JLabel badge=new JLabel(c.getType(),SwingConstants.CENTER); badge.setOpaque(true); badge.setBackground("戶外".equals(c.getType())?new Color(25,105,58):UiStyle.BLUE); badge.setForeground(Color.WHITE); badge.setFont(UiStyle.font(Font.BOLD,12)); badge.setBounds(12,12,54,24); art.add(badge);
        JLabel cityLabel=new JLabel(c.getCity()); cityLabel.setForeground(Color.WHITE); cityLabel.setFont(UiStyle.font(Font.BOLD,13)); cityLabel.setBounds(200,12,80,24); art.add(cityLabel);
        p.add(art,BorderLayout.NORTH);
        JPanel text=new JPanel(new GridLayout(0,1,0,4)); text.setOpaque(false);
        JLabel t=new JLabel(c.getName()); t.setForeground(Color.WHITE); t.setFont(UiStyle.h2());
        JLabel sub=new JLabel(shortText(c.getAddress(),28)); sub.setForeground(UiStyle.MUTED); sub.setFont(UiStyle.small());
        JLabel info=new JLabel("★ 4."+(c.getId()%5+4)+"　今日 "+(8+c.getId()%14)+" 人　容量 "+c.getCapacity()); info.setForeground(new Color(245,246,250)); info.setFont(UiStyle.body());
        JLabel st=new JLabel("● "+c.getStatus()); st.setForeground("開放".equals(c.getStatus())?UiStyle.GREEN:UiStyle.AMBER); st.setFont(UiStyle.font(Font.BOLD,13));
        text.add(t); text.add(sub); text.add(info); text.add(st); p.add(text,BorderLayout.CENTER);
        JPanel actions=new JPanel(new GridLayout(1,2,10,0)); actions.setOpaque(false); JButton b=UiStyle.cta("查看 / 編輯"); b.addActionListener(e->pick(c)); JButton m=UiStyle.ghost("地圖"); m.addActionListener(e->BrowserUtil.open((c.getMapUrl()==null||c.getMapUrl().isEmpty())?"https://www.google.com/maps/search/"+c.getAddress():c.getMapUrl())); actions.add(b);actions.add(m); p.add(actions,BorderLayout.SOUTH); return p;
    }
    private String shortText(String s,int n){ if(s==null)return ""; return s.length()>n?s.substring(0,n)+"...":s; }
    private void pick(Court c){ id.setText(String.valueOf(c.getId())); fCity.setSelectedItem(c.getCity()); name.setText(c.getName()); addr.setText(c.getAddress()); fType.setSelectedItem(c.getType()); cap.setText(String.valueOf(c.getCapacity())); fStatus.setSelectedItem(c.getStatus()); map.setText(c.getMapUrl()==null?"":c.getMapUrl()); selectedTitle.setText(c.getName()); selectedMeta.setText(c.getCity()+"｜"+c.getType()+"｜容量 "+c.getCapacity()+" 人｜"+c.getStatus()); }
    private Court formData(){ Court c=new Court(); c.setId(id.getText().isEmpty()?0:Integer.parseInt(id.getText())); c.setCity(String.valueOf(fCity.getSelectedItem())); c.setName(name.getText()); c.setAddress(addr.getText()); c.setType(String.valueOf(fType.getSelectedItem())); c.setCapacity(Integer.parseInt(cap.getText().isEmpty()?"0":cap.getText())); c.setStatus(String.valueOf(fStatus.getSelectedItem())); c.setMapUrl(map.getText()); return c; }
    private void save(){ try{svc.save(formData()); clearForm(); load();}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());} }
    private void delete(){ if(id.getText().isEmpty())return; if(JOptionPane.showConfirmDialog(this,"確定刪除？")==JOptionPane.YES_OPTION){svc.delete(Integer.parseInt(id.getText()));clearForm();load();} }
    private void clearForm(){ id.setText("");name.setText("");addr.setText("");cap.setText("");map.setText("");fCity.setSelectedItem("全部");fType.setSelectedIndex(0);fStatus.setSelectedIndex(0); selectedTitle.setText("尚未選取球場"); selectedMeta.setText("請從左側球場卡片選擇場地"); }
}
