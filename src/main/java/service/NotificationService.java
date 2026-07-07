package service; import java.util.*; import model.Notification; public interface NotificationService{ void add(int m,String t,String c); List<Notification> list(int m); void readAll(int m); }
