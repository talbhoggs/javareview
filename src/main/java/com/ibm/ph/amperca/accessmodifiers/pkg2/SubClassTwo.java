package com.ibm.ph.amperca.accessmodifiers.pkg2;

import com.ibm.ph.amperca.accessmodifiers.pkg1.ParentClass;

public class SubClassTwo extends ParentClass {
   
    public static void main(String[] args) {
        SubClassTwo subClassTwo = new SubClassTwo();
        // cannot access private modifier because different package
        // subClassTwo.privateValue = "privateUpdate"; 

        // cannot access default modifier because different package
        // subClassTwo.defaultValue = "defaultUpdate"; 

        subClassTwo.protectedValue = "protectedUpdate";
        subClassTwo.publicValue = "publicUpdate";
    }
}
