package Test;

import range.Range;

public class Program {
    public void run(){
        Range r1 = new Range(10 , 1 , -2);
        Range r2 = new Range(2 , 10 , 2);
        Range r3 = new Range(6);
        Range r4 = new Range(2 , 8);

        System.out.println("Length of r1 = " + r1.Length());    //Length
        System.out.println("Value at index 3 of r1 : " + r1.get(3));
        System.out.println("Range...." + r1);


        System.out.println("Length of r2 = " + r2.Length());    //Length
        System.out.println("Value at index 3 of r2 : " + r2.get(3));
        System.out.println("Range...." + r2);




        System.out.println("Length of r3 = " + r3.Length());    //Length
        System.out.println("Value at index 3 of r3 : " + r3.get(3));
        System.out.println("Range...." + r3);



        System.out.println("Length of r4 = " + r4.Length());    //Length
        System.out.println("Value at index 3 of r4 : " + r4.get(3));
        System.out.println("Range...." + r4);








    }





}
