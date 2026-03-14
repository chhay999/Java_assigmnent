package tuktuk;

public class Driver {
    private int id;
    private String name;
    private String vehicleNo;
    private String contact;

    public Driver(int id, String name, String vehicleNo, String contact) {
        this.id = id;
        this.name = name;
        this.vehicleNo = vehicleNo;
        this.contact = contact;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getVehicleNo() { return vehicleNo; }
    public String getContact() { return contact; }

    public void setName(String name) { this.name = name; }
    public void setVehicleNo(String vehicleNo) { this.vehicleNo = vehicleNo; }
    public void setContact(String contact) { this.contact = contact; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Vehicle: " + vehicleNo + ", Contact: " + contact;
    }
}