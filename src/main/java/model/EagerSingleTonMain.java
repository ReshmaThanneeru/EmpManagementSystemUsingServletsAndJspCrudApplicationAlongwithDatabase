package model;

public class EagerSingleTonMain {
    public static void main(String[] args) {
        EagerSingleTon eagerSingleTon=EagerSingleTon.getInstance();
        eagerSingleTon.setId(101);
        eagerSingleTon.setName("john");
        System.out.println("Printing the hashcode of student s::"+eagerSingleTon.hashCode());
        System.out.println(eagerSingleTon.getId());
        System.out.println(eagerSingleTon.getName());

        EagerSingleTon eagerSingleTon2=EagerSingleTon.getInstance();
        eagerSingleTon2.setId(102);
        eagerSingleTon2.setName("jenny");
        System.out.println("Printing the hashcode of student s::"+eagerSingleTon2.hashCode());
        System.out.println(eagerSingleTon2.getId());
        System.out.println(eagerSingleTon2.getName());

        EagerSingleTon eagerSingleTon3 =EagerSingleTon.getInstance();
        eagerSingleTon3.setId(103);
        eagerSingleTon3.setName("anu");
        System.out.println("Printing the hashcode of student s::"+ eagerSingleTon3.hashCode());
        System.out.println(eagerSingleTon3.getId());
        System.out.println(eagerSingleTon3.getName());
    }
}
/*
* ❗ So if you want to store multiple students like (101/John, 102/Jenny,
* 103/Anu), the singleton design you're using is not suitable.
* Your current singleton design can only hold the latest values (103, "anu"), not all three.

If you want to hold multiple objects, you need to change the design.
*
* Your current singleton design can only hold the latest values (103, "anu"), not all three.
If you want to hold multiple objects, you need to change the design.
* If your goal is to store multiple data entries (like multiple students),
 this approach doesn't work, because the singleton only has space (fields) for one record, which keeps getting overwritten.
* */
