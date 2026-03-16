package com.pilotes.pilotes_app.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object that represents an order in API responses.
 *
 * <p>Used to decouple the internal {@code Order} entity from the JSON
 * payload returned to clients.</p>
 *
 * @author Pilotes Team
 */
public class OrderDTO {

    /** Unique identifier of the order. */
    private Long id;

    /** Delivery address for the order. */
    private String deliveryAddress;

    /** Number of pilotes included in the order. */
    private Long numberOfPilotes;

    /** Total price of the order (numberOfPilotes × unit price). */
    private BigDecimal orderTotal;

    /**
     * Current status of the order.
     * {@code true} means the order is active; {@code false} means it has expired.
     */
    private Boolean status;

    /**
     * Returns the order identifier.
     *
     * @return the order id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the order identifier.
     *
     * @param id the order id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the delivery address.
     *
     * @return the delivery address
     */
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    /**
     * Sets the delivery address.
     *
     * @param deliveryAddress the delivery address to set
     */
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * Returns the number of pilotes in the order.
     *
     * @return the number of pilotes
     */
    public Long getNumberOfPilotes() {
        return numberOfPilotes;
    }

    /**
     * Sets the number of pilotes in the order.
     *
     * @param numberOfPilotes the number of pilotes to set
     */
    public void setNumberOfPilotes(Long numberOfPilotes) {
        this.numberOfPilotes = numberOfPilotes;
    }

    /**
     * Returns the total price of the order.
     *
     * @return the order total
     */
    public BigDecimal getOrderTotal() {
        return orderTotal;
    }

    /**
     * Sets the total price of the order.
     *
     * @param orderTotal the order total to set
     */
    public void setOrderTotal(BigDecimal orderTotal) {
        this.orderTotal = orderTotal;
    }

    /**
     * Returns the current status of the order.
     *
     * @return {@code true} if active, {@code false} if expired
     */
    public Boolean getStatus() {
        return status;
    }

    /**
     * Sets the status of the order.
     *
     * @param status {@code true} for active, {@code false} for expired
     */
    public void setStatus(Boolean status) {
        this.status = status;
    }
}
