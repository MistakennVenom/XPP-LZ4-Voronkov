import java.io.Serializable;
import java.text.*;
import java.util.*;

class User implements Serializable {
    private String name, surName, sex;
    private Date birthday;
    private static final DateFormat df = new SimpleDateFormat("dd.MM.yyyy");

    public User(String name, String surName, String sex, String birthday) {
        this.name = name; this.surName = surName; this.sex = sex;
        try { this.birthday = df.parse(birthday); } catch (ParseException e) {}
    }
    @Override
    public String toString() { return name + " " + surName + " (" + sex + ")"; }
}

class MetroCard implements Serializable {
    private String serNum, colledge;
    private User usr;
    private double balance;

    public MetroCard(String serNum, User usr, String colledge, double balance) {
        this.serNum = serNum; this.usr = usr; this.colledge = colledge; this.balance = balance;
    }
    public String getSerNum() { return serNum; }
    public double getBalance() { return balance; }
    public void setBalance(double b) { this.balance = b; }
    @Override
    public String toString() { return "Card #" + serNum + " [" + usr + "] Balance: " + balance; }
}
