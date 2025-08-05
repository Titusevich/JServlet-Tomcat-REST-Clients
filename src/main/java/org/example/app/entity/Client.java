package org.example.app.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "nick_instagram")
    private String nickInstagram;

    @Column(name = "location")
    private String location;

    @Column(name = "department_nova_poshta")
    private String departmentNovaPoshta;

    @Column(name = "phone")
    private String phone;

    @Column(name = "orders")
    private String orders;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNickInstagram() {
        return nickInstagram;
    }

    public void setNickInstagram(String nickInstagram) {
        this.nickInstagram = nickInstagram;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDepartmentNovaPoshta() {
        return departmentNovaPoshta;
    }

    public void setDepartmentNovaPoshta(String departmentNovaPoshta) {
        this.departmentNovaPoshta = departmentNovaPoshta;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOrders() {
        return orders;
    }

    public void setOrders(String orders) {
        this.orders = orders;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(id, client.id) &&
                Objects.equals(firstName, client.firstName) &&
                Objects.equals(lastName, client.lastName) &&
                Objects.equals(nickInstagram, client.nickInstagram) &&
                Objects.equals(location, client.location) &&
                Objects.equals(departmentNovaPoshta, client.departmentNovaPoshta) &&
                Objects.equals(phone, client.phone) &&
                Objects.equals(orders, client.orders);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, nickInstagram, location,
                departmentNovaPoshta, phone, orders);
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", nickInstagram='" + nickInstagram + '\'' +
                ", location='" + location + '\'' +
                ", departmentNovaPoshta='" + departmentNovaPoshta + '\'' +
                ", phone='" + phone + '\'' +
                ", orders='" + orders + '\'' +
                '}';
    }
}
