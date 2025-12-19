package entity;

public class Invoice {
    private  int id;
    private int custId;
    private  int vehicleId;
    private int serviceId;

    public int getId() {
        return id;
    }

    public int getCustId() {
        return custId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public Invoice(int id, int custId, int vehicleId, int serviceId) {
        this.id = id;
        this.custId = custId;
        this.vehicleId = vehicleId;
        this.serviceId = serviceId;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", custId=" + custId +
                ", vehicleId=" + vehicleId +
                ", serviceId=" + serviceId +
                '}';
    }
}
