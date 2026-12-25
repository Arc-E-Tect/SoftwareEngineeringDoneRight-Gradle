package com.arc_e_tect.example.hexapp.adapter.outbound.notification;

// DELIBERATE VIOLATION §5 — Outbound adapter calls an inbound port
// Rule triggered: "outbound_adapters_must_not_depend_on_inbound_ports"
// The application core calls an outbound adapter, never the other way round. By calling an inbound
// port, this adapter re-enters the core from its far side, which hides one use case calling another
// inside infrastructure code. Reaching an API from the outside, over HTTP or a broker, is allowed.
import com.arc_e_tect.example.hexapp.port.in.PlaceOrderPort;

/**
 * Outbound adapter for order notifications. This class intentionally violates the Hexagonal
 * Architecture rule that outbound adapters must not depend on inbound ports.
 */
public class NotifyingOrderAdapter {

    private final PlaceOrderPort placeOrder;

    public NotifyingOrderAdapter(PlaceOrderPort placeOrder) {
        this.placeOrder = placeOrder;
    }

    public void notifyShortage(String product) {
        placeOrder.placeOrder(product);
    }
}
