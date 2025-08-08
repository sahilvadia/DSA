package org.dsa.course2.lineards.array.customarray;

public class Main {
    public static void main(String[] args) {
        MyArray array = new MyArray(5);
        array.insert(1);
        array.insert(2);
        array.insert(3);
        array.insert(4);
        array.insert(4);

        array.insert(4);



//        System.out.println("Before the deletion : "+array);
//
//        array.removeAt(1);
//        System.out.println("After the deletion : "+array);
//        System.out.println("Max element : "+array.max());
//        System.out.println("Min element : "+array.min());
//        System.out.println("Sum of all element : "+array.sum());
//
        array.reverse();
        System.out.println(array);
        System.out.println("Length : "+array.length());



//        System.out.println("index of 2 value : "+array.indexOf(2));

    }



}
