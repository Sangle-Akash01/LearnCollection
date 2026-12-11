package com.lib._javaProject;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class CollectionIteration {
    private static Address addr;

    public static void main(String[] args) {
        Address addr = new Address();
        addr.setPost("Patole");
        addr.setTaluka("Sinnar");
        addr.setDistric("Nashik");

        int id = 0;


        Student stu1 = new Student(++id, "Akash Sangle", "Mechanical Engineering", addr, 80000.00);
        Student stu2 = new Student(++id, "Akash Sangle", "Mechanical Engineering", addr, 80000.00);

        Student stu3 = new Student(++id, "Akash Sangle", "Mechanical Engineering", addr, 80000.00);

        Student stu4 = new Student(++id, "Akash Sangle", "Mechanical Engineering", addr, 80000.00);

        Student stu5 = new Student(++id, "Akash Sangle", "Mechanical Engineering", addr, 80000.00);

        List<Student> stuList = new ArrayList<>();
        stuList.add(stu1);
        stuList.add(stu2);
        stuList.add(stu3);
        stuList.add(stu4);
        stuList.add(stu5);

        System.out.println(stuList.size());

//        for(int i = 0; i < stuList.size();i++){
//            System.out.println(stuList.get(i).getBranch());
//        }

//        for (Student student : stuList) {

//            System.out.println(student);
//        }

//        stuList.forEach(s-> System.out.println(s.getAddress()));

//        ListIterator<Student> ListIterator = stuList.listIterator();
//
//        while(ListIterator.hasNext()){
//            Student stu = ListIterator.next();
//            System.out.println(stu.getFees());
//        }


    }
}
