package model;

public class Student {
    private int id;
    private String name;
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public Student() {
        super();
    }

    public static void main(String[] args) {
        String str="hello";
        String str1="hello";
        System.out.println("Hash code of str:;"+str.hashCode());
        System.out.println("Hash code of str1::"+str1.hashCode());

        Student s=new Student(1,"john");
        System.out.println("Printing the hashcode of student s::"+s.hashCode());
        System.out.println(s.getId());
        System.out.println(s.getName());

        Student s1=new Student(2,"jessy");
        System.out.println("Printing the hashcode of student s1::"+s1.hashCode());
        System.out.println(s1.getId());
        System.out.println(s1.getName());

        Student s2=new Student();
        System.out.println("Printing the hashcode of student s2 which is default constructor::"+s2.hashCode());
    }
}
