package entity;

public class Customer {
    private int id;
    private String name;
    private String pno;

    public Customer(int id, String name, String pno) {
        this.id = id;
        this.name = name;
        this.pno = pno;
    }

    public int getId() {
        return id;
    }

    public String getPno() {
        return pno;
    }

    public String getName() {
        return name;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setPno(String pno) {
        this.pno = pno;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", pno='" + pno + '\'' +
                '}';
    }
}
