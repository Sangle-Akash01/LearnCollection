package com.lib._javaProject;

public  class Student
{
    public void hi() {
        System.out.println("i am in parent class");
    }

    long id;
    String name;
    String branch;
    Address address;
    double fees;

    public Student(){

    }
    public Student(long id, String name, String branch,Address add, double fees){
     this.id = id;
     this.name = name;
     this.branch = branch;
     this.address = add;
     this.fees=fees;
    }

    public long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getBranch(){
        return branch;
    }
    public Address getAddress(){
        return address;
    }
    public double getFees(){
        return fees;
    }
    public void setId(long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setBranch(String branch){
        this.branch = branch;
    }
    public void setAddress(Address add){
        this.address = add;
    }
    public void setFees(double fees){
        this.fees = fees;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                ", address=" + address +
                ", fees=" + fees +
                '}';
    }
}
