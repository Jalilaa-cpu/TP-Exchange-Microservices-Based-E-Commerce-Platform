package org.project.msachat.entities;

import lombok.Data;

@Data
public class Product {
    private Long id;
    private String productName;
    private String cat;
    private double price;
}
