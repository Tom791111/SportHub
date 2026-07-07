package util;
import java.awt.Desktop;
import java.net.URI;
public class BrowserUtil {
    public static void open(String url) {
        try { if (url == null || url.trim().isEmpty()) return; Desktop.getDesktop().browse(new URI(url.replace(" ", "%20"))); }
        catch (Exception e) { throw new RuntimeException("無法開啟連結：" + url, e); }
    }
}
