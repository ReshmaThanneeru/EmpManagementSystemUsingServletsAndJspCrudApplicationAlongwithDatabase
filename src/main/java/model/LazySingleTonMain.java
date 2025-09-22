package model;

public class LazySingleTonMain {
    public static void main(String[] args) {
        LazySingleTon lazySingleTon = LazySingleTon.getInstance();
        lazySingleTon.setId(101);
        lazySingleTon.setName("lazySingleTon");
        System.out.println("Hashcode of lazySingleTon::"+lazySingleTon.hashCode());
        System.out.println("Using the toString() of lazySingleTon = " + lazySingleTon);
        System.out.println(lazySingleTon.getId());
        System.out.println(lazySingleTon.getName());

        LazySingleTon lazySingleTon2 = LazySingleTon.getInstance();
        System.out.println("Hashcode of lazySingleTon2::"+lazySingleTon2.hashCode());

        System.out.println(lazySingleTon2.getId());
        System.out.println(lazySingleTon2.getName());
    }
}
