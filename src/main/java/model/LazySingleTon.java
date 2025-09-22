package model;

public class LazySingleTon {
    private static LazySingleTon instance=null;
    private int id;
    private String name;

    public LazySingleTon(int id, String name) {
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
    //make the dc as private
    private LazySingleTon() {
        super();
    }
    //Create the getInstance static method to return the class object
    public static final LazySingleTon getInstance() {
        if(instance==null){
            instance=new LazySingleTon();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "LazySingleTon{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
