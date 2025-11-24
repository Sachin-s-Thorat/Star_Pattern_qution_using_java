package com.Prattern_printing;

public class Trangle {

    public void tranglePattren(int s){

        for(int i=1;i<=s;i++){
            for(int j=1;j<=i;j++){

                System.out.print("  *");
            }
            System.out.println();

        }
    }
   // second trangle qution is inverted trangle
    public void invertedTrangle(int s){

        for(int i=s;i>=0;i--){
            for(int j=0;j<=i;j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}
