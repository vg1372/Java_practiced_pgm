/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


class Employee {

    private int id;
    private String name;
    private double phone;
    private String locat;
    private String email;

    public Employee(String email, int id, String locat, String name, double phone) {
        this.email = email;
        this.id = id;
        this.locat = locat;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPhone() {
        return phone;
    }

    public String getLocat() {
        return locat;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Employee{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", phone=").append(phone);
        sb.append(", locat=").append(locat);
        sb.append(", email=").append(email);
        sb.append('}');
        return sb.toString();
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(double phone) {
        this.phone = phone;
    }

    public void setLocat(String locat) {
        this.locat = locat;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    

    


}

