package com.lib._javaProject;

public class Address
{
    long id;
    String post;
    String taluka;
    String Distric;

    public Address() {
    }

    public Address(long id, String post, String taluka, String distric) {
        this.id = id;
        this.post = post;
        this.taluka = taluka;
        Distric = distric;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getTaluka() {
        return taluka;
    }

    public void setTaluka(String taluka) {
        this.taluka = taluka;
    }

    public String getDistric() {
        return Distric;
    }

    public void setDistric(String distric) {
        Distric = distric;
    }

    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", post='" + post + '\'' +
                ", taluka='" + taluka + '\'' +
                ", Distric='" + Distric + '\'' +
                '}';
    }
}
