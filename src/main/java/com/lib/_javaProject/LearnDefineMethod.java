package com.lib._javaProject;

import javax.xml.crypto.Data;

public class LearnDefineMethod extends Student implements LearnInterfaseAndClassMethod
{
//    int id;
//    long nu;
//    String obj;
//    double no;
//    float val;
//    byte hi;
//    char character;

//  public Data dataMethod(){
//        return null ;
//    }
//    @Override
//    public void  hi(){
//        System.out.println("i am in child class of hi method");
//    }

    @Override
    public void writtenSchoolInformation() {
        System.out.println("my school is very nice ");
    }

    @Override
    public String calculatedSumOfFess() {
        return "10+10";
    }

    public static void main(String[] args) {

//        Student stu = new LearnDefineMethod();
//        System.out.println(stu.getAddress());
//        stu.hi();

        LearnInterfaseAndClassMethod liac = new LearnDefineMethod();
//        LearnDefineMethod ll = new LearnInterfaseAndClassMethod(); using child class refreance we cant refer the parent class java not accept thsi kind of scenarions
        liac.writtenSchoolInformation();
        liac.printHello();
    }
}
