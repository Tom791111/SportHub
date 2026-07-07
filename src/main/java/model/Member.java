package model;

public class Member {
    private int id;
    private String account, password, name, role, city, level, position, status;
    private int heightCm, weightKg, xp;
    private String hand, favoriteMode, playStyle, bio;
    private double rating, winRate;

    public Member() {}

    public Member(int id, String account, String password, String name, String role, String city, String level, String position, String status) {
        this.id = id;
        this.account = account;
        this.password = password;
        this.name = name;
        this.role = role;
        this.city = city;
        this.level = level;
        this.position = position;
        this.status = status;
    }

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getAccount(){return account;} public void setAccount(String v){account=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
    public String getCity(){return city;} public void setCity(String v){city=v;}
    public String getLevel(){return level;} public void setLevel(String v){level=v;}
    public String getPosition(){return position;} public void setPosition(String v){position=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public int getHeightCm(){return heightCm;} public void setHeightCm(int v){heightCm=v;}
    public int getWeightKg(){return weightKg;} public void setWeightKg(int v){weightKg=v;}
    public String getHand(){return hand;} public void setHand(String v){hand=v;}
    public String getFavoriteMode(){return favoriteMode;} public void setFavoriteMode(String v){favoriteMode=v;}
    public String getPlayStyle(){return playStyle;} public void setPlayStyle(String v){playStyle=v;}
    public String getBio(){return bio;} public void setBio(String v){bio=v;}
    public double getRating(){return rating;} public void setRating(double v){rating=v;}
    public double getWinRate(){return winRate;} public void setWinRate(double v){winRate=v;}
    public int getXp(){return xp;} public void setXp(int v){xp=v;}
}
