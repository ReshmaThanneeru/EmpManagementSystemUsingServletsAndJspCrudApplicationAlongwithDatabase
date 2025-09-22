package model;

public class EagerSingleTon {
    //While loading the class it readily  available to create the object of the class.
    private static final EagerSingleTon instance = new EagerSingleTon();
    private int id;
    private String name;
    public EagerSingleTon(int id, String name) {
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

    //Make the DC as private
    private EagerSingleTon() {
        super();
    }
    //Create the getInstance static method to return the class object
    public static final EagerSingleTon getInstance() {
        return instance;
    }
}

