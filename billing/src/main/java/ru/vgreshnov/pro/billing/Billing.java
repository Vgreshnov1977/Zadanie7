package ru.vgreshnov.pro.billing;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Billing {
    private String price;

    public Billing() {
    }

    public Billing(String price) {
        this.price = price;
    }
}
