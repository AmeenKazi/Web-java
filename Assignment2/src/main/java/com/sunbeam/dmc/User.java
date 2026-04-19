package com.sunbeam.dmc;
import java.sql.Date;

public class User {
    private int id;
    private String name, passwd, email, addr, role;
    private Date birth;

    public User() {}
    public User(int id, String name, String passwd, String email, String addr, Date birth, String role) {
        this.id = id; this.name = name; this.passwd = passwd; this.email = email; 
        this.addr = addr; this.birth = birth; this.role = role;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPasswd() { return passwd; }
    public String getEmail() { return email; }
    public String getAddr() { return addr; }
    public Date getBirth() { return birth; }
    public String getRole() { return role; }
}
