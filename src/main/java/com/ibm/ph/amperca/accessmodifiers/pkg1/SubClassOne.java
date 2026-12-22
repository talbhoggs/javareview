package com.ibm.ph.amperca.accessmodifiers.pkg1;

public class SubClassOne extends  ParentClass {

    public static void main(String[] args) {
        SubClassOne subClassOne = new SubClassOne();
    
        // private access modifier can only access variable 
        // on the same class
        // subClassOne.privateValue= "privateUpdate";

        // can access because there on the same package
        subClassOne.defaultValue = "updateDefault"; // default access modifier
        subClassOne.protectedValue = "updateProtected"; // protected access modifier
        subClassOne.publicValue = "updatePublic"; // public accesss modifier
    }
    
}
