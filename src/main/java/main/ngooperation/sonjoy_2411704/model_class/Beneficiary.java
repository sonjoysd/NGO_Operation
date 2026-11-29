package main.ngooperation.sonjoy_2411704.model_class;

import main.ngooperation.User;

import java.io.Serializable;

public class Beneficiary extends User implements Serializable {
    public Beneficiary(int userId, String password, String userName, String phone, String role, String mail) {
        super(userId, password, userName, phone, role, mail);
    }
}
