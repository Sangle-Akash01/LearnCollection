package com.lib._javaProject;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.Stack;

public class Que_StackLearn
{
    public static void main(String[] args) {

//        Queue q = new ArrayDeque();//First IN First Out
//        q.add(100)  ;
//        q.add(110)  ;
//        q.add(120)  ;
//        q.add(130)  ;

//        q.remove();
//        q.remove();

//        System.out.println(q);


//     Integer value = (Integer) q.peek();//head value of que
//
//        System.out.println(value);
//        Integer val = (Integer) q.poll();
//        System.out.println(val);
//        Integer val1 = (Integer) q.poll();
//        System.out.println(val1);
//        Integer val2 = (Integer) q.poll();
//        System.out.println(val2);
//        q.clear();
//        System.out.println(q);

//        Iterator itr = q.iterator();
//        while(itr.hasNext()){
//            int num = (int) itr.next();
//            System.out.println(num);
//        }

//    Integer num = (Integer) q.element();
//        System.out.println(num);
//        Integer num1 = (Integer) q.element();
//        System.out.println(num1);


Stack stk = new Stack();

stk.push(10 );
stk.push(11 );
stk.push(12);
stk.push(13);
        stk.push(13);
//        stk.pop();
//stk.pop(); // First In Last Out

        System.out.println(stk);
        int val = stk.search(10);
        System.out.println(val);
        int val1 = stk.search(12);
        System.out.println(val1);

        int vall = stk.capacity();
        System.out.println(vall);
    }
}
