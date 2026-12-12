package com.lib._javaProject;

public interface LearnInterfaseAndClassMethod
{
    public abstract void writtenSchoolInformation();
    public abstract String calculatedSumOfFess();

    default void printHello(){
        System.out.println("hello Akash");
    }
   static String stuInfo(){
        return "Student";
   }


}
