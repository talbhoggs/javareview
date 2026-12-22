package com.ibm.ph.amperca.accessmodifiers;

public class Main {
   // private
   // default
   // protected
   // public
   
   private String privateName = "Charles";
   public String publicName = "Name";
   

   public static void main(String[] args) {
      Main mainInstance = new Main();

      // cann access private variable because it is in
      // the same class
      mainInstance.privateName = "test";
      mainInstance.publicName = "test";
   }
}

class MainDifferentClass{
   /*
   public static void main(String[] args) {
      Main mainInstance = new Main();

      // cannot access private variable because it is in
      // the different class
      // mainInstance.privateName = "test"; // compiler error
      mainInstance.publicName = "test";
   }
   */
}
