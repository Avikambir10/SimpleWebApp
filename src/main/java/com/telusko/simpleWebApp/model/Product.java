package com.telusko.simpleWebApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

//C:\Program Files\Eclipse Adoptium\jdk-21.0.8.9-hotspot\
@Data
@AllArgsConstructor
public class Product {

    private int prodId;
    private String prodName;
    private int price;

    public Product() {
    }

    public Product(String prodName, int price, int prodId) {
        this.prodName = prodName;
        this.price = price;
        this.prodId = prodId;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public int getProdId() {
        return prodId;
    }

    public void setProdId(int prodId) {
        this.prodId = prodId;
    }


//    @Override
//    public String toString() {
//        return "Product{" +
//                "prodId=" + prodId +
//                ", prodName='" + prodName + '\'' +
//                ", price=" + price +
//                '}';
//    }
}
