package com.scaler.inheritancelabevening.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Customer extends User {
    private String shippingAddress;
}
