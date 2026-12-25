package com.arc_e_tect.example.hexapp.adapter.inbound.messaging;

// DELIBERATE VIOLATION §6 — A class named DTO
// Rule triggered: "classes_must_not_be_named_dto"
// "DTO" comes from the layered architecture, where data classes are passed from one layer to the
// next. In a hexagon this class has a role: it is the request an inbound adapter receives, so its
// name should be OrderRequest.

/**
 * An order as it arrives in a message. This class intentionally has a name that does not tell its
 * role.
 */
public class OrderDTO {

    private String product;

    public String getProduct() {
        return product;
    }
}
