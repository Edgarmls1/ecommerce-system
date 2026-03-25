package com.example;

public class Customer {
    private int CustomerId;
    private String Email;
    private String Address;
    private String Nickname;

    public Customer(int customerId, String email, String address, String nickname) {
        this.CustomerId = customerId;
        this.Email = email;
        this.Address = address;
        this.Nickname = nickname;
    }

    public String toString() {
        return "#" + CustomerId + " - " + Nickname + " - " + Email;
    }

    public int getCustomerId() {
        return CustomerId;
    }

    public String getEmail() {
        return Email;
    }

    public String getAddress() {
        return Address;
    }

    public String getNickname() {
        return Nickname;
    }

    public void setEmail(String email) {
        this.Email = email;
    }

    public void setAddress(String address) {
        this.Address = address;
    }

    public void setNickname(String nickname) {
        this.Nickname = nickname;
    }
}
