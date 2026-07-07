package util;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class UiStyle {
    public static final Color BG = new Color(6, 8, 12);
    public static final Color NAVY = new Color(3, 5, 9);
    public static final Color PANEL = new Color(10, 14, 21);
    public static final Color CARD = new Color(17, 22, 31);
    public static final Color CARD_DARK = new Color(11, 15, 22);
    public static final Color CARD_2 = new Color(24, 31, 43);
    public static final Color BLUE = new Color(37, 99, 235);
    public static final Color ORANGE = new Color(255, 106, 0);
    public static final Color AMBER = new Color(255, 178, 60);
    public static final Color GREEN = new Color(68, 210, 95);
    public static final Color LIME = new Color(98, 255, 70);
    public static final Color TEXT = new Color(248, 250, 252);
    public static final Color MUTED = new Color(166, 176, 194);
    public static final Color LINE = new Color(48, 59, 76);

    public static Font title() { return new Font("Microsoft JhengHei", Font.BOLD, 30); }
    public static Font heroTitle() { return new Font("Arial", Font.BOLD | Font.ITALIC, 46); }
    public static Font h2() { return font(Font.BOLD, 18); }
    public static Font body() { return font(Font.PLAIN, 14); }
    public static Font small() { return font(Font.PLAIN, 12); }
    public static Font number() { return new Font("Arial", Font.BOLD, 34); }
    public static Font font(int style, int size) { return new Font("Microsoft JhengHei", style, size); }

    public static JButton primary(String s) { return button(s, BLUE, Color.WHITE, null); }
    public static JButton cta(String s) { return button(s, ORANGE, Color.WHITE, null); }
    public static JButton ghost(String s) { return button(s, CARD_DARK, Color.WHITE, new LineBorder(LINE)); }
    public static JButton outlineOrange(String s) { return button(s, CARD_DARK, ORANGE, new LineBorder(ORANGE)); }
    private static JButton button(String s, Color bg, Color fg, Border line) {
        JButton b = new JButton(s);
        b.setBackground(bg); b.setForeground(fg); b.setFocusPainted(false);
        b.setBorder(new CompoundBorder(line == null ? new LineBorder(bg) : line, new EmptyBorder(10, 18, 10, 18)));
        b.setFont(font(Font.BOLD, 14)); b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JLabel label(String s) { JLabel l = new JLabel(s); l.setFont(body()); l.setForeground(TEXT); return l; }
    public static JLabel muted(String s) { JLabel l = new JLabel(s); l.setFont(small()); l.setForeground(MUTED); return l; }

    public static JPanel card() { return card(CARD); }
    public static JPanel darkCard() { return card(CARD_DARK); }
    public static JPanel card(Color bg) {
        JPanel p = new JPanel(); p.setBackground(bg);
        p.setBorder(new CompoundBorder(new LineBorder(LINE), new EmptyBorder(16,16,16,16)));
        return p;
    }
    public static JTextField field() {
        JTextField f = new JTextField(); f.setFont(body()); f.setForeground(TEXT); f.setCaretColor(TEXT); f.setBackground(new Color(13, 18, 27));
        f.setBorder(new CompoundBorder(new LineBorder(LINE), new EmptyBorder(9, 12, 9, 12))); return f;
    }
    public static void styleCombo(JComboBox<?> c) { c.setFont(body()); c.setForeground(TEXT); c.setBackground(new Color(13,18,27)); c.setBorder(new LineBorder(LINE)); }
    public static void styleTable(JTable table) {
        table.setFont(body()); table.setRowHeight(38); table.setBackground(CARD); table.setForeground(TEXT); table.setGridColor(new Color(35,43,56));
        table.setSelectionBackground(new Color(34, 71, 130)); table.setSelectionForeground(Color.WHITE); table.setShowVerticalLines(false);
        JTableHeader h = table.getTableHeader(); h.setBackground(NAVY); h.setForeground(Color.WHITE); h.setFont(font(Font.BOLD,13)); h.setPreferredSize(new Dimension(h.getPreferredSize().width, 38));
    }
    public static JPanel hero(String title, String subtitle) {
        JPanel hero = new HeroBasketballPanel(); hero.setLayout(new BorderLayout(10, 6)); hero.setBorder(new EmptyBorder(32, 32, 32, 32));
        JLabel t = new JLabel(title); t.setFont(heroTitle()); t.setForeground(Color.WHITE);
        JLabel sub = new JLabel(subtitle); sub.setFont(font(Font.BOLD, 15)); sub.setForeground(new Color(238, 241, 247));
        hero.add(t, BorderLayout.NORTH); hero.add(sub, BorderLayout.CENTER); return hero;
    }
    public static JPanel statCard(String label, String value, String accent) {
        JPanel p = new GlassPanel(); p.setLayout(new BorderLayout(6, 4)); p.setBorder(new CompoundBorder(new LineBorder(LINE), new EmptyBorder(14,16,14,16)));
        JLabel l = muted(label); JLabel v = new JLabel(value); v.setFont(number()); v.setForeground(TEXT); JLabel a = new JLabel(accent); a.setForeground(GREEN); a.setFont(font(Font.BOLD, 13));
        p.add(l, BorderLayout.NORTH); p.add(v, BorderLayout.CENTER); p.add(a, BorderLayout.EAST); return p;
    }
    public static class GlassPanel extends JPanel {
        public GlassPanel(){ setOpaque(false); }
        protected void paintComponent(Graphics g){ Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); g2.setColor(new Color(18,24,34,225)); g2.fillRoundRect(0,0,getWidth()-1,getHeight()-1,22,22); g2.setColor(new Color(255,255,255,24)); g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,22,22); g2.dispose(); super.paintComponent(g); }
    }
    public static class HeroBasketballPanel extends JPanel {
        public HeroBasketballPanel(){ setOpaque(false); }
        protected void paintComponent(Graphics g) { Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); int w=getWidth(),h=getHeight();
            GradientPaint gp=new GradientPaint(0,0,new Color(10,14,22),w,h,new Color(40,22,10)); g2.setPaint(gp); g2.fillRoundRect(0,0,w,h,28,28);
            g2.setColor(new Color(255,106,0,150)); g2.fillOval(w-230,-90,330,330);
            g2.setColor(new Color(255,255,255,22)); for(int i=0;i<8;i++){ g2.drawLine(0, h-i*26, w, h-80-i*22); }
            drawBasketball(g2, w-175, 38, 95, new Color(169,75,25,210));
            g2.setFont(new Font("Arial",Font.BOLD|Font.ITALIC,40)); g2.setColor(new Color(255,255,255,32)); g2.drawString("PLAY HARD", w-360, h-36);
            g2.dispose(); super.paintComponent(g); }
    }
    public static class CourtArtPanel extends JPanel {
        private final String type; private final int seed;
        public CourtArtPanel(String type, int seed){ this.type=type; this.seed=seed; setOpaque(false); }
        protected void paintComponent(Graphics g){ Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); int w=getWidth(),h=getHeight();
            Color a = "戶外".equals(type)?new Color(24,76,53):new Color(22,45,90); Color b = "戶外".equals(type)?new Color(12,20,16):new Color(12,16,28);
            g2.setPaint(new GradientPaint(0,0,a,w,h,b)); g2.fillRoundRect(0,0,w,h,20,20);
            g2.setColor(new Color(255,255,255,55)); g2.setStroke(new BasicStroke(2)); g2.drawRect(22,h/2-18,w-44,36); g2.drawOval(w/2-35,h/2-35,70,70); g2.drawLine(w/2, h/2-54, w/2, h/2+54);
            drawHoop(g2, w-70, 22); drawBasketball(g2, 18+(seed*23)%Math.max(30,w-80), 18+(seed*17)%Math.max(30,h-70), 38, new Color(225,96,26,230));
            g2.setColor(new Color(255,106,0,130)); g2.fillRoundRect(0,h-8,w,8,0,0); g2.dispose(); super.paintComponent(g); }
    }
    public static void drawBasketball(Graphics2D g2, int x, int y, int size, Color color){
        g2.setColor(color); g2.fillOval(x,y,size,size); g2.setColor(new Color(20,20,20,145)); g2.setStroke(new BasicStroke(Math.max(2,size/18))); g2.drawOval(x,y,size,size); g2.drawArc(x+size/8,y,size*3/4,size,78,205); g2.drawArc(x+size/8,y,size*3/4,size,-102,205); g2.drawLine(x+size/2,y,x+size/2,y+size); g2.drawLine(x,y+size/2,x+size,y+size/2);
    }
    public static void drawHoop(Graphics2D g2, int x, int y){
        g2.setStroke(new BasicStroke(3)); g2.setColor(new Color(230,235,245,150)); g2.drawRect(x,y,38,28); g2.setColor(ORANGE); g2.drawOval(x+7,y+27,25,8); g2.setColor(new Color(255,255,255,70)); for(int i=0;i<5;i++) g2.drawLine(x+10+i*5,y+34,x+15+i*3,y+52);
    }

    public static JPanel metricCard(String type, String label, String value, String accent) {
        JPanel p = new MetricCardPanel(type); p.setLayout(null);
        JLabel l = new JLabel(label); l.setForeground(MUTED); l.setFont(font(Font.BOLD, 15)); l.setBounds(78, 16, 150, 24); p.add(l);
        JLabel v = new JLabel(value); v.setForeground(TEXT); v.setFont(number()); v.setBounds(78, 43, 170, 42); p.add(v);
        JLabel a = new JLabel(accent); a.setForeground(GREEN); a.setFont(font(Font.BOLD, 13)); a.setBounds(210, 50, 95, 24); p.add(a);
        return p;
    }
    public static class MetricCardPanel extends GlassPanel {
        private final String type;
        public MetricCardPanel(String type){ this.type=type; setPreferredSize(new Dimension(230,100)); }
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int x=18, y=24; g2.setStroke(new BasicStroke(3));
            g2.setColor(new Color(255,106,0,240));
            if("people".equals(type)){
                g2.drawOval(x+8,y,16,16); g2.drawOval(x+31,y+2,13,13); g2.drawArc(x+1,y+18,34,28,0,180); g2.drawArc(x+26,y+20,28,22,0,180);
            } else if("calendar".equals(type)){
                g2.drawRoundRect(x+3,y+3,42,38,8,8); g2.drawLine(x+3,y+15,x+45,y+15); g2.drawLine(x+14,y-1,x+14,y+8); g2.drawLine(x+34,y-1,x+34,y+8); g2.fillRect(x+15,y+23,8,8); g2.fillRect(x+28,y+23,8,8);
            } else if("flame".equals(type)){
                g2.fillOval(x+14,y+20,24,24); g2.drawArc(x+8,y+4,38,46,210,210); g2.drawArc(x+18,y+0,22,38,200,210);
            } else {
                drawBasketball(g2, x+4, y+2, 42, new Color(255,106,0,230));
            }
            g2.dispose();
        }
    }

    public static String[] CITIES = {"全部","基隆市","臺北市","新北市","桃園市","新竹市","新竹縣","苗栗縣","臺中市","彰化縣","南投縣","雲林縣","嘉義市","嘉義縣","臺南市","高雄市","屏東縣","宜蘭縣","花蓮縣","臺東縣","澎湖縣","金門縣","連江縣"};
}
