package com.student;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class S {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String n;
    String e;
    String p;
    String c;

    public int getId()      { return id; }
    public String getN()    { return n; }
    public String getE()    { return e; }
    public String getP()    { return p; }
    public String getC()    { return c; }

    public void setId(int id)   { this.id = id; }
    public void setN(String n)  { this.n = n; }
    public void setE(String e)  { this.e = e; }
    public void setP(String p)  { this.p = p; }
    public void setC(String c)  { this.c = c; }
}
