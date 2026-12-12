package com.lib._javaProject;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapLearn
{
    public static void main(String[] args)
    {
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

        Map<Long,Student> stuHashMap = new HashMap<>();
        stuHashMap.put(10L,stu1);
        stuHashMap.put(11L,stu2);
        stuHashMap.put(12L,stu3);
        stuHashMap.put(13L,stu4);
        stuHashMap.put(14L,stu5);

//        stuHashMap.forEach((a,b)->{
//            System.out.println("key"+a);
//            System.out.println("Student = "+b);
//        });



//       for(Map.Entry<Long,Student> student : stuHashMap.entrySet())
//       {
//           System.out.println(student.getKey().hashCode());
////           System.out.println( student.getValue());
//       }

      for(Long keySet : stuHashMap.keySet()){
          System.out.println(keySet);

      }

//        for(Student stu : stuHashMap.values())
//        {
//            System.out.println(stu);
//        }

//        Iterator<Map.Entry<Long , Student>> mapIterator  = stuHashMap.entrySet().iterator();
//        while (mapIterator.hasNext()){
//            Long key = mapIterator.next().getKey();
//            System.out.println(key);
//        }

//        boolean check  = stuHashMap.containsKey(11L);
//        System.out.println(check);


    }
}




























































































































































































































































































































































